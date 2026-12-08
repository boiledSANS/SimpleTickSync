package loggamja.sync;

//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;

public class TickSyncSetting extends Screen {
    private final Screen parent;

    // ESC 메뉴가 아닌 다른 곳(API 등)에서도 열릴 수 있으므로, 닫을 때 돌아갈 화면을 직접 기억한다
    public TickSyncSetting(Screen parent) {
        super(Component.translatable("ticksync.setting.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();

        int buttonWidth = 169;
        int buttonHeight = 20;
        int spacing = 25;

        int startX = this.width / 2 - buttonWidth / 2;
        int startY = this.height / 5;

        var toggles = TickSyncOptionTable.TOGGLES;

        for (int i = 0; i < toggles.length; i++) {
            var def = toggles[i];
            int current = def.getter().getAsInt();

            Button toggleButton = Button.builder(
                            Component.translatable(def.labelKeys()[current]),
                            button -> {
                                int next = (def.getter().getAsInt() + 1) % def.stateCount();
                                def.setter().accept(next);
                                button.setMessage(Component.translatable(def.labelKeys()[next]));
                                TickSyncConfig.INSTANCE.save();
                            })
                    .pos(startX, startY + i * spacing)
                    .size(buttonWidth, buttonHeight)
                    .tooltip(Tooltip.create(Component.translatable(def.tooltipKey())))
                    .build();

            this.addRenderableWidget(toggleButton);
        }

        int y = startY + toggles.length * spacing;
        addIntSlider(startX, y, buttonWidth, buttonHeight, 1, 50, 1,
                () -> TickSyncConfig.INSTANCE.marginMs, v -> TickSyncConfig.INSTANCE.marginMs = v,
                v -> Component.translatable("ticksync.option.margin", v), "ticksync.tooltip.margin");
        addIntSlider(startX, y + spacing, buttonWidth, buttonHeight, 100, 1000, 100,
                () -> TickSyncConfig.INSTANCE.syncIntervalMs, v -> TickSyncConfig.INSTANCE.syncIntervalMs = v,
                v -> Component.translatable("ticksync.option.interval", String.format("%.1f", v / 1000.0)), "ticksync.tooltip.interval");

        this.addRenderableWidget(
                Button.builder(Component.translatable("ticksync.setting.ok"), button -> this.onClose())
                        .pos(startX, startY + (toggles.length + 2) * spacing)
                        .size(buttonWidth, buttonHeight)
                        .build()
        );
    }

    // min~max 정수 슬라이더 (step 단위로 끊김)
    private void addIntSlider(int x, int y, int w, int h, int min, int max, int step,
                              IntSupplier get, IntConsumer set, IntFunction<Component> label, String tooltipKey) {
        AbstractSliderButton slider = new AbstractSliderButton(x, y, w, h, Component.empty(), (get.getAsInt() - min) / (double) (max - min)) {
            { this.updateMessage(); }

            @Override
            protected void updateMessage() {
                this.setMessage(label.apply(get.getAsInt()));
            }

            @Override
            protected void applyValue() {
                set.accept(min + (int) Math.round(this.value * (max - min) / step) * step);
            }
        };
        slider.setTooltip(Tooltip.create(Component.translatable(tooltipKey)));
        this.addRenderableWidget(slider);
    }

    // 1.21.5 이하는 super가 배경(블러)까지 그리므로 제목은 super 다음에 그려야 함
    // 1.21.6부터는 알파가 0인 글자색은 보이지 않으므로 0xFFFFFFFF를 씀
    @Override
    //? if >=26.1 {
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        super.extractRenderState(context, mouseX, mouseY, delta);
        context.centeredText(this.font, Component.translatable("ticksync.setting.title"), this.width / 2, 20, 0xFFFFFFFF);
    }
    //?} else {
    /*public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredString(this.font, Component.translatable("ticksync.setting.title"), this.width / 2, 20, 0xFFFFFFFF);
    }
    *///?}

    @Override
    public void onClose() {
        ScreenCompat.setScreen(parent);
        TickSyncConfig.INSTANCE.save();
    }
}

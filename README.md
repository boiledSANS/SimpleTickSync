# Simple Tick Sync

[Tick Sync](https://github.com/LogGamja/TickSync) (by LogGamja, MIT) 2.0.3 beta를 간단하게 고친 포크입니다.
A simplified fork of Tick Sync 2.0.3 beta.

## 원본과 다른 점
- 설정(ESC → Simple Tick Sync 설정)
  - 틱 동기화 켜기/끄기
  - **여유 시간 1~50ms** 슬라이더
  - **갱신 간격 0.1~1.0초** 슬라이더
  - 디버그 화면 켜기/끄기
- 자동 모드, "빠르게" 모드 제거: 틱은 늦추기만 하고 앞당기지 않습니다.
- 모드 ID `simpleticksync`: 원본 Tick Sync와 함께 설치할 수 없습니다(원본은 빼고 넣으세요).

## 참고
- 여유 시간은 실제로 1프레임보다 작아지지 않습니다. 너무 낮으면 패킷을 놓쳐 1틱(50ms) 끊길 수 있습니다. (5ms 정도 추천)
- 갱신 간격을 0.1초로 해도 샘플을 다시 모으는 시간 때문에 실제로는 약 0.2초보다 자주 보정하지 않습니다. (0.2초로 두는거 추천드립니다.)
- 다운로드: [Releases](../../releases)
- Fabric, Minecraft 1.21.1 ~ 26.3, Fabric API 필요

---

## 원본 README

This mod was created to be used for playing command block / datapack based world contents, and I take no responsibility for use for any other purpose.

이 모드는 커맨드 블록 또는 데이터팩 기반의 월드 콘텐츠를 플레이하는 데 사용할 목적으로 제작되었으며 이외의 목적으로 사용하는 경우 개발자는 책임을 지지 않습니다.

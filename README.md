# NeuroTrade Assistant

Android-first companion for manual XAUUSD trading. Milestone 0.1 is a local prototype: risk calculator, signal checklist, and trade journal. No trade execution and no TradingView webhook connection yet.

## Build
GitHub Actions builds a debug APK on each push. Open Actions → Android Debug APK → Artifacts.

## Safety
No MT5 credentials are requested. Verify contract size, tick size/value, and point definition with your broker before relying on position sizing. The supplied webhook endpoint is not verified.
package com.oplus.systemui.notification.aon;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonRuleManager$loadDataFromSettingProvider$2$1 implements Runnable {
    public /* synthetic */ long $intervalTime;
    public /* synthetic */ boolean $isEnabled;
    public /* synthetic */ List $rules;
    public /* synthetic */ AonRuleManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        AonRuleManager aonRuleManager = this.this$0;
        boolean z = this.$isEnabled;
        long j = this.$intervalTime;
        List list = this.$rules;
        synchronized (aonRuleManager) {
            aonRuleManager.setEnabled(z);
            aonRuleManager.setCountIntervalTime(j);
            aonRuleManager.ruleDetail.clear();
            aonRuleManager.ruleDetail.addAll(list);
        }
    }
}

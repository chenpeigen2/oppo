package com.oplus.systemui.statusbar.seeding;

import com.android.systemui.plugins.statusbar.SeedlingPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingPluginManager$appSwitchObserver$1$onAppSwitch$1 implements Runnable {
    public /* synthetic */ String $exitPkg;
    public /* synthetic */ boolean $isTransientHide;
    public /* synthetic */ String $resumePkg;
    public /* synthetic */ int $resumePkgUserId;
    public /* synthetic */ String $resumingActivityName;
    public /* synthetic */ SeedlingPluginManager$appSwitchObserver$1 this$0;
    public /* synthetic */ SeedlingPluginManager this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getBundle().putString("state", "onFrontAppSwitched");
        this.this$0.getBundle().putString("app_switch_exit_pkg", this.$exitPkg);
        this.this$0.getBundle().putString("app_switch_resume_pkg", this.$resumePkg);
        this.this$0.getBundle().putInt("app_switch_resume_pkg_user_id", this.$resumePkgUserId);
        this.this$0.getBundle().putString("app_switch_resume_activity", this.$resumingActivityName);
        this.this$0.getBundle().putBoolean("isTransientHide", this.$isTransientHide);
        SeedlingPlugin seedlingPlugin = this.this$1.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(this.this$0.getBundle());
        }
    }
}

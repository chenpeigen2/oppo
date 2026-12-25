package com.oplus.keyguard.security.view;

import android.util.Log;
import com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimPukViewController$updateMessage$msg$1 implements KeyguardCustomizeManager.OnAllowPukInputCallBack {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardSimPukViewController this$0;

    @Override // com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager.OnAllowPukInputCallBack
    public final void isAllowPukInput(boolean z) {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardAbsKeyInputView-->getMessage OnAllowPukInputCallBack callback");
                }
                OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.this$0.mView;
                OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
                oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(z, false);
                break;
            default:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardSimPukViewController-->onSimCheckResponse OnAllowPukInputCallBack callback");
                }
                OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView2 = (OplusKeyguardAbsKeyInputView) this.this$0.mView;
                OplusKeyguardAbsKeyInputView.Companion companion2 = OplusKeyguardAbsKeyInputView.Companion;
                oplusKeyguardAbsKeyInputView2.setPasswordEntryEnabled(z, false);
                break;
        }
    }
}

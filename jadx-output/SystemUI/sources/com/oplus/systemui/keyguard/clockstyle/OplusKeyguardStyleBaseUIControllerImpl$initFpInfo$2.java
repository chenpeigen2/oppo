package com.oplus.systemui.keyguard.clockstyle;

import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2 implements Runnable {
    public /* synthetic */ JSONObject $jsonObject;
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 $onFpInfoPublished;
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $onFpInfoPublished;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            switch (this.$r8$classId) {
                case 0:
                    ((OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0) this.$onFpInfoPublished).invoke();
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->onBaseUiPluginLoadedSuccess");
                    }
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = (OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished;
                    OplusKeyguardStyleBaseUIControllerImpl.Companion companion = OplusKeyguardStyleBaseUIControllerImpl.Companion;
                    oplusKeyguardStyleBaseUIControllerImpl.tryUpdateAffordanceContainer();
                    View view = ((OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished).baseUIAffordanceContainer;
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl2 = (OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished;
                    if (view != null) {
                        oplusKeyguardStyleBaseUIControllerImpl2.updateState(1);
                    } else {
                        oplusKeyguardStyleBaseUIControllerImpl2.updateKeyguardNotificationMinBottomPaddingForOverlay(false);
                    }
                    ((OplusKeyguardBottomAreaColorHelper) ((OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished).keyguardBottomAreaColorHelper.get()).addCallback(((OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished).affordanceColorChangeCallback);
                    OplusKeyguardBottomAreaControllerEx keyguardBottomAreaController = ((OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished).getKeyguardBottomAreaController();
                    View unused = ((OplusKeyguardStyleBaseUIControllerImpl) this.$onFpInfoPublished).baseUIAffordanceContainer;
                    keyguardBottomAreaController.updateStateAfterPluginChanged();
                    break;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Settings.Global.putString(this.this$0.context.getContentResolver(), "fingerprint_icon_info", this.$jsonObject.toString());
        OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 oplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 = this.$onFpInfoPublished;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$onFpInfoPublished = oplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }
}

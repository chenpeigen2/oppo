package com.oplus.systemui.aod.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyAodController extends BaseAodController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.EmptyAodController$startShow$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ EmptyAodController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseRootLayout rootLayout;
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.getDreamingStarted() && (rootLayout = this.this$0.getRootLayout()) != null) {
                        rootLayout.setBackgroundColor(this.this$0.getContext().getColor(R.color.aod_clock_black));
                        break;
                    }
                    break;
                default:
                    if (((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() != 0 && !KeyguardVFXController.Companion.getInstance(this.this$0.getContext()).isSOAFullyShowOrInterrupt()) {
                        String tag = this.this$0.getTAG();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->updateRootBgColor set background transparent.", "SystemUi--Aod");
                        }
                        BaseRootLayout rootLayout2 = this.this$0.getRootLayout();
                        if (rootLayout2 != null) {
                            rootLayout2.setBackgroundColor(0);
                            break;
                        }
                    } else {
                        String tag2 = this.this$0.getTAG();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->updateRootBgColor set background aod_clock_black.", "SystemUi--Aod");
                        }
                        BaseRootLayout rootLayout3 = this.this$0.getRootLayout();
                        if (rootLayout3 != null) {
                            rootLayout3.setBackgroundColor(this.this$0.getContext().getColor(R.color.aod_clock_black));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public EmptyAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void clearAllComponent() {
        super.clearAllComponent();
        DreamHelper dreamHelper = DreamHelper.getInstance();
        dreamHelper.mDreamPolicy = null;
        dreamHelper.mCreatedDreamPolicy = null;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void startShow(boolean z) {
        super.startShow(z);
        DreamHelper.getInstance().mDreamPolicy = this;
        Handler displayStateChangeHandler = getDisplayStateChangeHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        displayStateChangeHandler.post(anonymousClass1);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateRootBgColor() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            anonymousClass1.run();
        } else {
            getDisplayStateChangeHandler().post(anonymousClass1);
        }
    }
}

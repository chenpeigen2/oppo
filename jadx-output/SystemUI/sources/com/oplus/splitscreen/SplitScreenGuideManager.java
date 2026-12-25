package com.oplus.splitscreen;

import android.content.Context;
import android.content.res.Configuration;
import android.os.OplusKeyEventManager;
import android.view.KeyEvent;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.oplus.splitscreen.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenGuideManager {
    public static volatile SplitScreenGuideManager sInstance;
    public final AnonymousClass1 mDisplaysChanged;
    public final AnonymousClass3 mKeyEventCallback;
    public final AnonymousClass2 mRotationController;
    public Context mUiContext = null;
    public SplitScreenFingerGuideDialog mFingerGuideDialog = null;
    public Executor mMainExecutor = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.SplitScreenGuideManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ SplitScreenGuideManager this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            SplitScreenGuideManager splitScreenGuideManager = this.this$0;
            Executor executor = splitScreenGuideManager.mMainExecutor;
            if (executor == null || splitScreenGuideManager.mFingerGuideDialog == null) {
                LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager", "onDisplayConfigurationChanged() no init.");
                return;
            }
            SplitScreenGuideManager$$ExternalSyntheticLambda0 splitScreenGuideManager$$ExternalSyntheticLambda0 = new SplitScreenGuideManager$$ExternalSyntheticLambda0(1);
            splitScreenGuideManager$$ExternalSyntheticLambda0.f$0 = this;
            splitScreenGuideManager$$ExternalSyntheticLambda0.f$1 = configuration;
            VarHandle.storeStoreFence();
            executor.execute(splitScreenGuideManager$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.SplitScreenGuideManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements DisplayChangeController.OnDisplayChangingListener {
        public /* synthetic */ SplitScreenGuideManager this$0;

        @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
        public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
            if (i2 != i3) {
                this.this$0.dismissGuidDialog("onDisplayChange");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.SplitScreenGuideManager$3, reason: invalid class name */
    public final class AnonymousClass3 implements OplusKeyEventManager.OnKeyEventObserver {
        public /* synthetic */ SplitScreenGuideManager this$0;

        public final void onKeyEvent(KeyEvent keyEvent) {
            int action = keyEvent.getAction();
            int keyCode = keyEvent.getKeyCode();
            int repeatCount = keyEvent.getRepeatCount();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onKeyEvent action=", action, keyCode, ",keycode=", ",repeatCount=");
            sbM.append(repeatCount);
            LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager", sbM.toString());
            if (action == 0) {
                if (keyCode == 3) {
                    this.this$0.dismissGuidDialog("KEYCODE_HOME");
                }
                if (keyCode == 187 && repeatCount == 0) {
                    this.this$0.dismissGuidDialog("KEYCODE_APP_SWITCH");
                }
            }
        }
    }

    public SplitScreenGuideManager() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplaysChanged = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRotationController = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyEventCallback = anonymousClass3;
    }

    public static SplitScreenGuideManager getInstance() {
        if (sInstance == null) {
            synchronized (SplitToggleHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SplitScreenGuideManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void dismissGuidDialog(String str) {
        Executor executor = this.mMainExecutor;
        if (executor == null || this.mFingerGuideDialog == null) {
            LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager", "dismissGuidDialog() no init.".concat(str));
            return;
        }
        SplitScreenGuideManager$$ExternalSyntheticLambda0 splitScreenGuideManager$$ExternalSyntheticLambda0 = new SplitScreenGuideManager$$ExternalSyntheticLambda0(0);
        splitScreenGuideManager$$ExternalSyntheticLambda0.f$0 = this;
        splitScreenGuideManager$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        executor.execute(splitScreenGuideManager$$ExternalSyntheticLambda0);
    }
}

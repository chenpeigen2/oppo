package com.oplus.systemui.common.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.common.dialog.OplusDialogControllerEx;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusThemeSystemUiDialog extends Dialog implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusThemeSystemUiDialog";
    public final ConfigurationController configurationController;
    public final OplusDialogControllerEx dialogController;
    private final SystemUIDialogManager dialogManager;
    private final Lazy dismissReceiver$delegate;
    public boolean isDismissed;
    public int lastHeight;
    public int lastWidth;
    private CopyOnWriteArrayList<ILifeCycleCallback> lifecycleCallbacks;
    private final SysUiState sysUiState;
    public final int theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ILifeCycleCallback {
        void onStart();

        void onStop();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog$updateWindowSize$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusThemeSystemUiDialog this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusThemeSystemUiDialog oplusThemeSystemUiDialog = this.this$0;
            Companion companion = OplusThemeSystemUiDialog.Companion;
            oplusThemeSystemUiDialog.updateWindowSize();
        }
    }

    public OplusThemeSystemUiDialog(Context context, int i, float f, SystemUIDialogManager systemUIDialogManager, SysUiState sysUiState) {
        super(context, i);
        this.theme = i;
        this.dialogManager = systemUIDialogManager;
        this.sysUiState = sysUiState;
        this.lifecycleCallbacks = new CopyOnWriteArrayList<>();
        this.dialogController = (OplusDialogControllerEx) DependencyEx.sDependency.getDependency(OplusDialogControllerEx.class);
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
        this.lastWidth = Integer.MIN_VALUE;
        this.lastHeight = Integer.MIN_VALUE;
        OplusThemeSystemUiDialog$$ExternalSyntheticLambda0 oplusThemeSystemUiDialog$$ExternalSyntheticLambda0 = new OplusThemeSystemUiDialog$$ExternalSyntheticLambda0();
        oplusThemeSystemUiDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dismissReceiver$delegate = LazyKt__LazyJVMKt.lazy(oplusThemeSystemUiDialog$$ExternalSyntheticLambda0);
        SystemUIDialog.applyFlags(this, true);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setTitle(getClass().getSimpleName());
            attributes.privateFlags |= 64;
            window.setAttributes(attributes);
            window.setDimAmount(f);
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            applicationInfo.setEnableOnBackInvokedCallback(true);
        }
    }

    private final SystemUIDialog.DismissReceiver getDismissReceiver() {
        return (SystemUIDialog.DismissReceiver) this.dismissReceiver$delegate.getValue();
    }

    private final int getHeight() {
        return -1;
    }

    private final int getLandscapeWidthFromAttr() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.theme, new int[]{R.attr.qsDetailLandscapeWidth});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.qs_detail_lanscape_width));
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    private final int getWidth() {
        return -1;
    }

    public final void addLifeCycleCallback(ILifeCycleCallback iLifeCycleCallback) {
        this.lifecycleCallbacks.add(iLifeCycleCallback);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.isDismissed = true;
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.isDismissed) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
            return false;
        }
        Log.d("SystemUi--QuickSettings", "OplusThemeSystemUiDialog-->dispatchTouchEvent: dialog has dismissed, ignore");
        return false;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        if (isShowing()) {
            updateWindowSize();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        updateWindowSize();
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[onStart]", null, 8);
        getDismissReceiver().register();
        this.dialogManager.setShowing(this, true);
        ((SysUiStateImpl) this.sysUiState.setFlag(32768L, true)).commitUpdate(getContext().getDisplayId());
        GlobalUtils.updateDialogShowing(true, true);
        Iterator<ILifeCycleCallback> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
        this.configurationController.addCallback(this);
        this.dialogController.setDialog(this);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.lifecycleCallbacks.size(), "[onStop], lifecycleCallbacks.size: "), null, 8);
        getDismissReceiver().unregister();
        this.dialogManager.setShowing(this, false);
        ((SysUiStateImpl) this.sysUiState.setFlag(32768L, false)).commitUpdate(getContext().getDisplayId());
        GlobalUtils.updateDialogShowing(false, true);
        Iterator<ILifeCycleCallback> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
        this.dialogController.resetDialog();
        this.configurationController.removeCallback(this);
        this.lifecycleCallbacks.clear();
    }

    @Override // android.app.Dialog
    public final void show() {
        this.isDismissed = false;
        super.show();
    }

    public final void updateWindowSize() {
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            Handler mainThreadHandler = getContext().getMainThreadHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.post(anonymousClass1);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width == this.lastWidth && height == this.lastHeight) {
            return;
        }
        this.lastWidth = width;
        this.lastHeight = height;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("updateWindowSize, ", width, height, ",", "OplusThemeSystemUiDialog-->"));
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(width, height);
        }
    }
}

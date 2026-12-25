package com.oplus.systemui.common.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.CrossWindowBlurListeners;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.OplusQsDialogSupply;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.OplusQSDetail;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSDetailDialogProvider implements OplusThemeSystemUiDialog.ILifeCycleCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSDetailDialogProvider";
    private DetailAdapter adapter;
    private final QSFragmentHelper.BeginClosingCallback beginClosingCallback;
    private final Context context;
    public final float dimAmountWhenPowerSave;
    private OplusThemeSystemUiDialog innerDialog;
    private final Handler mainHandler;
    private final Lazy notificationQSContainer$delegate;
    private OplusQSDetail qsDetail;
    private final WeakReference<QSFragmentHelper.BeginClosingCallback> weakReferenceBeginClosingCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogHeight {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DialogHeight[] $VALUES;
        public static final DialogHeight ADAPTIVE_IMMUTABLE;
        public static final DialogHeight CHANGE;
        public static final DialogHeight CUSTOM;
        public static final DialogHeight IMMUTABLE_ONE;
        public static final DialogHeight IMMUTABLE_TWO;

        static {
            DialogHeight dialogHeight = new DialogHeight("IMMUTABLE_ONE", 0);
            IMMUTABLE_ONE = dialogHeight;
            DialogHeight dialogHeight2 = new DialogHeight("IMMUTABLE_TWO", 1);
            IMMUTABLE_TWO = dialogHeight2;
            DialogHeight dialogHeight3 = new DialogHeight("ADAPTIVE_IMMUTABLE", 2);
            ADAPTIVE_IMMUTABLE = dialogHeight3;
            DialogHeight dialogHeight4 = new DialogHeight("CHANGE", 3);
            CHANGE = dialogHeight4;
            DialogHeight dialogHeight5 = new DialogHeight("CUSTOM", 4);
            CUSTOM = dialogHeight5;
            DialogHeight[] dialogHeightArr = {dialogHeight, dialogHeight2, dialogHeight3, dialogHeight4, dialogHeight5};
            $VALUES = dialogHeightArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dialogHeightArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DialogHeight valueOf(String str) {
            return (DialogHeight) Enum.valueOf(DialogHeight.class, str);
        }

        public static DialogHeight[] values() {
            return (DialogHeight[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider$destroy$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $isInstantHide;
        public /* synthetic */ OplusQSDetailDialogProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.destroy(this.$isInstantHide);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider$showDetail$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20341 implements Runnable {
        public /* synthetic */ Function0 $dismissAction;
        public /* synthetic */ int $gfxScene;
        public /* synthetic */ String $gfxSceneDes;
        public /* synthetic */ boolean $isMediaOutputFromOutside;
        public /* synthetic */ DialogHeight $tileType;
        public /* synthetic */ View $view;
        public /* synthetic */ OplusQSDetailDialogProvider this$0;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            OplusQSDetailDialogProvider.showDetail$default(this.this$0, this.$view, this.$tileType, this.$isMediaOutputFromOutside, this.$gfxScene, this.$gfxSceneDes, this.$dismissAction, 64);
        }
    }

    public OplusQSDetailDialogProvider(Context context, DetailAdapter detailAdapter, float f, Handler handler) {
        this.context = context;
        this.adapter = detailAdapter;
        this.dimAmountWhenPowerSave = f;
        this.mainHandler = handler;
        this.notificationQSContainer$delegate = LazyKt__LazyJVMKt.lazy(new OplusQSDetailDialogProvider$$ExternalSyntheticLambda0());
        OplusQSDetailDialogProvider$beginClosingCallback$1 oplusQSDetailDialogProvider$beginClosingCallback$1 = new OplusQSDetailDialogProvider$beginClosingCallback$1();
        oplusQSDetailDialogProvider$beginClosingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.beginClosingCallback = oplusQSDetailDialogProvider$beginClosingCallback$1;
        this.weakReferenceBeginClosingCallback = new WeakReference<>(oplusQSDetailDialogProvider$beginClosingCallback$1);
    }

    private final View getNotificationQSContainer() {
        return (View) this.notificationQSContainer$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBehindViewAlpha(float f) {
        View notificationQSContainer;
        if (!((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
            View notificationQSContainer2 = getNotificationQSContainer();
            if (notificationQSContainer2 != null) {
                notificationQSContainer2.setAlpha(f);
                return;
            }
            return;
        }
        View qSPanelView = ((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).getQSPanelView();
        if (qSPanelView != null) {
            qSPanelView.setAlpha(f);
        }
        if (QsUtil.isPowerSavingMode() || !CrossWindowBlurListeners.getInstance().isCrossWindowBlurEnabled()) {
            View notificationQSContainer3 = getNotificationQSContainer();
            if (notificationQSContainer3 != null) {
                notificationQSContainer3.setAlpha(f);
                return;
            }
            return;
        }
        if (f == 1.0f) {
            View notificationQSContainer4 = getNotificationQSContainer();
            if (Intrinsics.areEqual(notificationQSContainer4 != null ? Float.valueOf(notificationQSContainer4.getAlpha()) : null, 1.0f) || (notificationQSContainer = getNotificationQSContainer()) == null) {
                return;
            }
            notificationQSContainer.setAlpha(f);
        }
    }

    private final void setDialogSupplyShowState(boolean z) {
        OplusQsDialogSupply qSDialogSupply;
        DetailAdapter detailAdapter = this.adapter;
        if (detailAdapter == null || (qSDialogSupply = detailAdapter.getQSDialogSupply()) == null) {
            return;
        }
        DetailAdapter detailAdapter2 = this.adapter;
        qSDialogSupply.setDialogShowState(z, detailAdapter2 != null ? detailAdapter2.getClass().getSimpleName() : null);
    }

    public static /* synthetic */ void showDetail$default(OplusQSDetailDialogProvider oplusQSDetailDialogProvider, View view, DialogHeight dialogHeight, boolean z, int i, String str, Function0 function0, int i2) throws Resources.NotFoundException {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        oplusQSDetailDialogProvider.showDetail(view, dialogHeight, z, i, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : function0, 0);
    }

    public final OplusThemeSystemUiDialog create(Function0 function0) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[create]  dismissAction " + function0 + " ", null, 8);
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = new OplusThemeSystemUiDialog(this.context, R.style.OPlus_Theme_AlertDialog, 0.1f, (SystemUIDialogManager) Dependency.sDependency.getDependencyInner(SystemUIDialogManager.class), (SysUiState) Dependency.sDependency.getDependencyInner(SysUiState.class));
        oplusThemeSystemUiDialog.addLifeCycleCallback(this);
        OplusQSDetailDialogProvider$create$1$1 oplusQSDetailDialogProvider$create$1$1 = new OplusQSDetailDialogProvider$create$1$1();
        oplusQSDetailDialogProvider$create$1$1.this$0 = this;
        oplusQSDetailDialogProvider$create$1$1.$dismissAction = function0;
        VarHandle.storeStoreFence();
        oplusThemeSystemUiDialog.setOnDismissListener(oplusQSDetailDialogProvider$create$1$1);
        this.innerDialog = oplusThemeSystemUiDialog;
        return oplusThemeSystemUiDialog;
    }

    public final void destroy(boolean z) {
        if (!Intrinsics.areEqual(Looper.myLooper(), this.mainHandler.getLooper())) {
            Handler handler = this.mainHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$isInstantHide = z;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
            return;
        }
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = this.innerDialog;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[destroy] isInstantHide=" + z + ", isShowing=" + (oplusThemeSystemUiDialog != null ? Boolean.valueOf(oplusThemeSystemUiDialog.isShowing()) : null), null, 8);
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog2 = this.innerDialog;
        if (oplusThemeSystemUiDialog2 != null) {
            if (z) {
                oplusThemeSystemUiDialog2.hide();
            }
            oplusThemeSystemUiDialog2.dismiss();
        }
        releaseDetail();
    }

    public final OplusThemeSystemUiDialog get() {
        return this.innerDialog;
    }

    public final OplusThemeSystemUiDialog getInnerDialog() {
        return this.innerDialog;
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStart() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[onStart]", null, 8);
        QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        WeakReference<QSFragmentHelper.BeginClosingCallback> weakReference = this.weakReferenceBeginClosingCallback;
        if (qSFragmentHelper.mCallbacks.contains(weakReference)) {
            return;
        }
        qSFragmentHelper.mCallbacks.add(weakReference);
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStop() throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[onStop]", null, 8);
        ((ScrimControllerEx) DependencyEx.sDependency.getDependency(ScrimControllerEx.class)).setQsDialogVisible(false);
        setDialogSupplyShowState(false);
        QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        qSFragmentHelper.mCallbacks.remove(this.weakReferenceBeginClosingCallback);
        releaseDetail();
    }

    public final void prepare(Function0 function0) {
        DetailAdapter detailAdapter;
        View viewCreateDetailView;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[prepare] innerDialog=" + this.innerDialog + ", qsDetail=" + this.qsDetail + " dismissAction " + function0, null, 8);
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = this.innerDialog;
        if (oplusThemeSystemUiDialog == null || this.qsDetail == null) {
            if (oplusThemeSystemUiDialog == null) {
                create(function0);
            }
            if (this.qsDetail == null) {
                Context context = this.context;
                Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
                View viewInflate = LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.qs_detail, (ViewGroup) null);
                viewInflate.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(android.R.id.content);
                if (viewGroup != null && (detailAdapter = this.adapter) != null && (viewCreateDetailView = detailAdapter.createDetailView(contextCreateDarkColorContext, viewInflate, viewGroup, false)) != null) {
                    viewGroup.addView(viewCreateDetailView);
                }
                this.qsDetail = (OplusQSDetail) viewInflate;
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[prepare] successed! innerDialog=" + this.innerDialog + ", qsDetail=" + this.qsDetail, null, 8);
        }
    }

    public final void releaseDetail() throws Resources.NotFoundException {
        COUISwitch cOUISwitch;
        OplusQSDetail oplusQSDetail = this.qsDetail;
        if (oplusQSDetail != null) {
            DialogHeight dialogHeight = DialogHeight.IMMUTABLE_ONE;
            if (oplusQSDetail.mIsShowQsDetail) {
                oplusQSDetail.mIsShowQsDetail = false;
                oplusQSDetail.handleShowingDetail(null, dialogHeight);
            }
        }
        OplusQSDetail oplusQSDetail2 = this.qsDetail;
        if (oplusQSDetail2 != null && (cOUISwitch = oplusQSDetail2.mQsDetailHeaderSwitch) != null) {
            cOUISwitch.stopLoading$1();
        }
        this.innerDialog = null;
        this.qsDetail = null;
    }

    public final void showDetail(View view, DialogHeight dialogHeight, boolean z, int i, String str, Function0 function0, int i2) throws Resources.NotFoundException {
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog;
        boolean z2;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[showDetail] " + view + ", tileType=" + dialogHeight + ", dismissAction" + function0 + " animateType=" + i2, null, 8);
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[showDetail] not mainThread, post", null, 8);
            Handler handler = this.mainHandler;
            RunnableC20341 runnableC20341 = new RunnableC20341();
            runnableC20341.this$0 = this;
            runnableC20341.$view = view;
            runnableC20341.$tileType = dialogHeight;
            runnableC20341.$isMediaOutputFromOutside = z;
            runnableC20341.$gfxScene = i;
            runnableC20341.$gfxSceneDes = str;
            runnableC20341.$dismissAction = function0;
            VarHandle.storeStoreFence();
            handler.post(runnableC20341);
            return;
        }
        prepare(function0);
        OplusQSDetail oplusQSDetail = this.qsDetail;
        if (oplusQSDetail == null || (oplusThemeSystemUiDialog = this.innerDialog) == null || oplusThemeSystemUiDialog.isShowing()) {
            return;
        }
        OplusQSDetail oplusQSDetail2 = this.qsDetail;
        if (oplusQSDetail2 != null) {
            oplusQSDetail2.setParentDialog(this);
        }
        OplusQSDetail oplusQSDetail3 = this.qsDetail;
        if (oplusQSDetail3 != null) {
            DetailAdapter detailAdapter = this.adapter;
            if (!oplusQSDetail3.mIsShowQsDetail) {
                oplusQSDetail3.mIsShowQsDetail = true;
                oplusQSDetail3.handleShowingDetail(detailAdapter, dialogHeight);
            }
        }
        setDialogSupplyShowState(true);
        GlobalUtils.sIsMediaOutputFromOutside = z;
        ((ScrimControllerEx) DependencyEx.sDependency.getDependency(ScrimControllerEx.class)).setQsDialogVisible(true);
        Companion.getClass();
        if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getSuperPowerSaveRepository().getInSuperPowerSaveMode() || ((BatteryControllerImpl) ((BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class))).mPowerSave) {
            z2 = true;
        } else {
            QsUtil qsUtil = QsUtil.INSTANCE;
            z2 = !CrossWindowBlurListeners.getInstance().isCrossWindowBlurEnabled();
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[showDetail] show dialog directly. isPowerSaveMode=", z2), null, 8);
        oplusThemeSystemUiDialog.setContentView(oplusQSDetail);
        oplusThemeSystemUiDialog.show();
        if (z2) {
            setBehindViewAlpha(0.0f);
            if (z) {
                oplusQSDetail.setWindowTranslucent(true);
                oplusQSDetail.updateBackground();
                Window window = oplusThemeSystemUiDialog.getWindow();
                if (window != null) {
                    window.setDimAmount(this.dimAmountWhenPowerSave);
                }
            }
        }
    }

    public OplusQSDetailDialogProvider(Context context, DetailAdapter detailAdapter, float f) {
        this(context, detailAdapter, f, 8);
    }

    public OplusQSDetailDialogProvider(Context context, DetailAdapter detailAdapter) {
        this(context, detailAdapter, 0.0f, 12);
    }

    public /* synthetic */ OplusQSDetailDialogProvider(Context context, DetailAdapter detailAdapter, float f, int i) {
        this(context, detailAdapter, (i & 4) != 0 ? 0.0f : f, context.getMainThreadHandler());
    }

    public final OplusThemeSystemUiDialog create() {
        return create(null);
    }
}

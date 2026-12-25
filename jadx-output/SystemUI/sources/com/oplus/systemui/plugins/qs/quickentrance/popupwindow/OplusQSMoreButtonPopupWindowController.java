package com.oplus.systemui.plugins.qs.quickentrance.popupwindow;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSFgs;
import com.android.systemui.plugins.qs.QSQuickEntrance;
import com.oplus.systemui.plugins.qs.CellAreaConfig$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.IComponentHostAbility;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplus.systemui.plugins.qs.OplusQSSpecialModeProvider;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.MediaViewModel;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController;
import com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindow;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSMoreButtonPopupWindowController implements QSQuickEntrance.CallBack {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSMoreButtonPopupWindowController";
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final OplusQSMoreButtonPopupWindowController$defaultCallback$1 defaultCallback;
    private final TileEditViewModel editViewModel;
    private final OplusQSFgsDialogController fgsDialogController;
    public int fgsNumPkg;
    private IComponentHostAbility hostAbility;
    public boolean isFgsNew;
    private final CoroutineScope mainScope;
    private WeakReference<View> moreBtn = new WeakReference<>(null);
    private OplusQSMoreButtonPopupWindow popupWindow;
    private final QSQuickEntrance qsQSQuickEntrance;
    private final OplusQSRootView rootView;
    private final OplusSeparateQSPlugin.IStub stub;
    private String userDescription;
    private Drawable userIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Callback {
        void handleClick(View view, OplusQSMoreButtonPopupWindow.Type type);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindowController$showPopupWindow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ View $more;
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.popupwindow.OplusQSMoreButtonPopupWindowController$showPopupWindow$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $isShowUserSwitcher;
            final /* synthetic */ String $mediaSwitchText;
            final /* synthetic */ View $more;
            final /* synthetic */ boolean $showMediaSwitch;
            int label;
            final /* synthetic */ OplusQSMoreButtonPopupWindowController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusQSMoreButtonPopupWindowController oplusQSMoreButtonPopupWindowController, Context context, boolean z, String str, boolean z2, View view, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQSMoreButtonPopupWindowController;
                this.$context = context;
                this.$showMediaSwitch = z;
                this.$mediaSwitchText = str;
                this.$isShowUserSwitcher = z2;
                this.$more = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$context, this.$showMediaSwitch, this.$mediaSwitchText, this.$isShowUserSwitcher, this.$more, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.qsQSQuickEntrance.addCallBack(this.this$0);
                OplusQSMoreButtonPopupWindowController oplusQSMoreButtonPopupWindowController = this.this$0;
                oplusQSMoreButtonPopupWindowController.popupWindow = new OplusQSMoreButtonPopupWindow(this.$context, oplusQSMoreButtonPopupWindowController.defaultCallback);
                OplusQSMoreButtonPopupWindow oplusQSMoreButtonPopupWindow = this.this$0.popupWindow;
                if (oplusQSMoreButtonPopupWindow != null) {
                    boolean z = this.$showMediaSwitch;
                    String str = this.$mediaSwitchText;
                    boolean z2 = this.$isShowUserSwitcher;
                    OplusQSMoreButtonPopupWindowController oplusQSMoreButtonPopupWindowController2 = this.this$0;
                    View view = this.$more;
                    oplusQSMoreButtonPopupWindow.updateMediaSwitch(z, str);
                    oplusQSMoreButtonPopupWindow.updateUsers(z2, oplusQSMoreButtonPopupWindowController2.userIcon, oplusQSMoreButtonPopupWindowController2.userDescription);
                    oplusQSMoreButtonPopupWindow.updateRedDotView(true);
                    oplusQSMoreButtonPopupWindow.updateFsg(oplusQSMoreButtonPopupWindowController2.fgsNumPkg, oplusQSMoreButtonPopupWindowController2.isFgsNew);
                    oplusQSMoreButtonPopupWindow.show(view, false);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, View view, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$more = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusQSMoreButtonPopupWindowController.this.new AnonymousClass1(this.$context, this.$more, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsShowUserSwitcher = OplusQSMoreButtonPopupWindowController.this.qsQSQuickEntrance.isShowUserSwitcher();
                List<GridData> allPersonalTiles = OplusQSMoreButtonPopupWindowController.this.editViewModel.getNormalState().getAllPersonalTiles();
                char c = 0;
                if (!(allPersonalTiles instanceof Collection) || !allPersonalTiles.isEmpty()) {
                    Iterator<T> it = allPersonalTiles.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((GridData) it.next()).getData() instanceof MediaViewModel) {
                            c = 1;
                            break;
                        }
                    }
                }
                boolean z = c ^ 1;
                String mediaSwitchItemText = OplusQSMoreButtonPopupWindowController.this.stub.getMediaSwitchItemText(this.$context);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("isShowUserSwitcher: ", "  showMediaSwitch: ", "OplusQSMoreButtonPopupWindowController-->", zIsShowUserSwitcher, z));
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(OplusQSMoreButtonPopupWindowController.this, this.$context, z, mediaSwitchItemText, zIsShowUserSwitcher, this.$more, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(mediaSwitchItemText);
                this.Z$0 = zIsShowUserSwitcher;
                this.I$0 = z ? 1 : 0;
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$d1nSPOJnXEq_sGZIwQxIIRII8eA(OplusQSMoreButtonPopupWindowController oplusQSMoreButtonPopupWindowController) throws Resources.NotFoundException {
        if (oplusQSMoreButtonPopupWindowController.rootView.isAttachedToWindow()) {
            OplusQSSpecialModeProvider.Companion companion = OplusQSSpecialModeProvider.Companion;
            if (!((Boolean) CellAreaConfig$$ExternalSyntheticOutline0.m(companion)).booleanValue() && !((Boolean) companion.getInstance().getSuperPowerSaveMode().getValue()).booleanValue()) {
                SeparateQSStatisicUtil.collectEditTitleTypeEvent(oplusQSMoreButtonPopupWindowController.context, "edit_tile_click", false);
                IComponentHostAbility iComponentHostAbility = oplusQSMoreButtonPopupWindowController.hostAbility;
                if (iComponentHostAbility != null) {
                    ((OplusQSRootViewComponent) iComponentHostAbility).enterEditMode(true);
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public OplusQSMoreButtonPopupWindowController(Context context, OplusQSFgsDialogController oplusQSFgsDialogController, QSQuickEntrance qSQuickEntrance, OplusSeparateQSPlugin.IStub iStub, TileEditViewModel tileEditViewModel, OplusQSRootView oplusQSRootView, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.fgsDialogController = oplusQSFgsDialogController;
        this.qsQSQuickEntrance = qSQuickEntrance;
        this.stub = iStub;
        this.editViewModel = tileEditViewModel;
        this.rootView = oplusQSRootView;
        this.mainScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        OplusQSMoreButtonPopupWindowController$defaultCallback$1 oplusQSMoreButtonPopupWindowController$defaultCallback$1 = new OplusQSMoreButtonPopupWindowController$defaultCallback$1();
        oplusQSMoreButtonPopupWindowController$defaultCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultCallback = oplusQSMoreButtonPopupWindowController$defaultCallback$1;
        this.userDescription = "";
    }

    public final IComponentHostAbility getHostAbility() {
        return this.hostAbility;
    }

    public final boolean hideCouiPopup() {
        this.qsQSQuickEntrance.removeCallBack(this);
        OplusQSMoreButtonPopupWindow oplusQSMoreButtonPopupWindow = this.popupWindow;
        if (oplusQSMoreButtonPopupWindow == null || !oplusQSMoreButtonPopupWindow.isShowing()) {
            return false;
        }
        OplusQSMoreButtonPopupWindow oplusQSMoreButtonPopupWindow2 = this.popupWindow;
        if (oplusQSMoreButtonPopupWindow2 != null) {
            oplusQSMoreButtonPopupWindow2.dismiss();
        }
        return true;
    }

    @Override // com.android.systemui.plugins.qs.QSQuickEntrance.CallBack
    public void onUserInfoChanged(String str, Drawable drawable) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSMoreButtonPopupWindowController-->".concat("icon: " + drawable));
        }
        this.userDescription = str;
        this.userIcon = drawable;
    }

    public final void setHostAbility(IComponentHostAbility iComponentHostAbility) {
        this.hostAbility = iComponentHostAbility;
    }

    public final void showEdit$1() {
        QSQuickEntrance qSQuickEntrance = this.qsQSQuickEntrance;
        OplusQSMoreButtonPopupWindowController$$ExternalSyntheticLambda0 oplusQSMoreButtonPopupWindowController$$ExternalSyntheticLambda0 = new OplusQSMoreButtonPopupWindowController$$ExternalSyntheticLambda0();
        oplusQSMoreButtonPopupWindowController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        qSQuickEntrance.handleEditClick(oplusQSMoreButtonPopupWindowController$$ExternalSyntheticLambda0);
    }

    public final void showPopupWindow(Context context, View view) {
        this.moreBtn = new WeakReference<>(view);
        hideCouiPopup();
        CoroutineTracingKt.launchTraced$default(this.mainScope, "OplusQSMoreButtonPopupWindowController-launch-showPopupWindow", this.bgDispatcher, null, new AnonymousClass1(context, view, null), 4);
    }

    public final void updateAppItemsLocked(List<QSFgs.QSRunningApp> list) {
        this.fgsDialogController.updateAppItemsLocked(list);
    }
}

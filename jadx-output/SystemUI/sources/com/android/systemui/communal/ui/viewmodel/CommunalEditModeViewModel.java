package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.communal.data.model.CommunalWidgetCategories;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalEditModeViewModel extends BaseCommunalViewModel {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_ADDED_APP_WIDGETS_KEY = "added_app_widgets";
    private static final String EXTRA_CATEGORY_EXCLUSION_FILTER = "category_exclusion_filter";
    private static final String EXTRA_DESIRED_WIDGET_HEIGHT = "desired_widget_height";
    private static final String EXTRA_DESIRED_WIDGET_WIDTH = "desired_widget_width";
    private static final String EXTRA_PICKER_DESCRIPTION = "picker_description";
    private static final String EXTRA_PICKER_TITLE = "picker_title";
    private static final String EXTRA_UI_SURFACE_KEY = "ui_surface";
    private static final String EXTRA_UI_SURFACE_VALUE = "widgets_hub";
    private static final String EXTRA_USER_ID_FILTER = "filtered_user_ids";
    private static final String TAG = "CommunalEditModeViewModel";
    private final MutableStateFlow _reorderingWidgets;
    private final AccessibilityManager accessibilityManager;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow canShowEditMode;
    private final Flow communalContent;
    private final CommunalInteractor communalInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Context context;
    private final Flow editModeShowing;
    private final Flow hubTransitionOut;
    private final Flow isCommunalContentVisible;
    public final boolean isEditMode;
    private final StateFlow isIdleOnCommunal;
    private final KeyguardStateController keyguardStateController;
    private final String launcherPackage;
    private final Logger logger;
    private final CommunalMetricsLogger metricsLogger;
    private final PackageManager packageManager;
    private final ResizeableItemFrameViewModel.Factory resizeableItemFrameViewModelFactory;
    private final Flow shouldShowEditModeLayout;
    private final Flow showDisclaimer;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel$onOpenWidgetPicker$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Resources $resources;
        final /* synthetic */ Function1 $startActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Resources resources, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$resources = resources;
            this.$startActivity = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalEditModeViewModel.this.new AnonymousClass2(this.$resources, this.$startActivity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow widgetContent = CommunalEditModeViewModel.this.communalInteractor.getWidgetContent();
                this.label = 1;
                obj = FlowKt.first(widgetContent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof CommunalContentModel.WidgetContent.Widget) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                arrayList2.add(((CommunalContentModel.WidgetContent.Widget) obj3).getProviderInfo());
            }
            try {
                this.$startActivity.invoke(CommunalEditModeViewModel.access$getWidgetPickerActivityIntent(CommunalEditModeViewModel.this, this.$resources, arrayList2));
                return Boxing.boxBoolean(true);
            } catch (Exception e) {
                Boxing.boxInt(Log.e(CommunalEditModeViewModel.TAG, "Failed to launch widget picker activity", e));
                return Boxing.boxBoolean(false);
            }
        }
    }

    public CommunalEditModeViewModel(CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardStateController keyguardStateController, MediaHost mediaHost, UiEventLogger uiEventLogger, LogBuffer logBuffer, CoroutineDispatcher coroutineDispatcher, CommunalMetricsLogger communalMetricsLogger, Context context, AccessibilityManager accessibilityManager, PackageManager packageManager, String str, MediaCarouselController mediaCarouselController, MediaViewModel.Factory factory, Lazy lazy, ResizeableItemFrameViewModel.Factory factory2) {
        super(communalSceneInteractor, communalInteractor, mediaHost, mediaCarouselController, factory, lazy);
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardStateController = keyguardStateController;
        this.uiEventLogger = uiEventLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        this.metricsLogger = communalMetricsLogger;
        this.context = context;
        this.accessibilityManager = accessibilityManager;
        this.packageManager = packageManager;
        this.launcherPackage = str;
        this.resizeableItemFrameViewModelFactory = factory2;
        this.logger = new Logger(logBuffer, TAG);
        this.isEditMode = true;
        StateFlow editModeState = communalSceneInteractor.getEditModeState();
        CommunalEditModeViewModel$special$$inlined$map$1 communalEditModeViewModel$special$$inlined$map$1 = new CommunalEditModeViewModel$special$$inlined$map$1();
        communalEditModeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = editModeState;
        VarHandle.storeStoreFence();
        this.editModeShowing = communalEditModeViewModel$special$$inlined$map$1;
        Boolean bool = Boolean.TRUE;
        this.isCommunalContentVisible = FlowKt.flowOf(bool);
        this.shouldShowEditModeLayout = FlowKt.flowOf(bool);
        this.showDisclaimer = BooleanFlowOperators.allOf(communalEditModeViewModel$special$$inlined$map$1, BooleanFlowOperators.not(communalInteractor.isDisclaimerDismissed()));
        Flow flowAllOf = BooleanFlowOperators.allOf(keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE), communalInteractor.getEditModeOpen());
        this.canShowEditMode = flowAllOf;
        this.hubTransitionOut = flowAllOf;
        this.communalContent = FlowKt.onEach(communalInteractor.getWidgetContent(), new CommunalEditModeViewModel$communalContent$1(this, null));
        this._reorderingWidgets = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isIdleOnCommunal = communalInteractor.isIdleOnCommunal();
    }

    public static final Intent access$getWidgetPickerActivityIntent(CommunalEditModeViewModel communalEditModeViewModel, Resources resources, ArrayList arrayList) {
        communalEditModeViewModel.getClass();
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setPackage(communalEditModeViewModel.launcherPackage);
        intent.putExtra(EXTRA_DESIRED_WIDGET_WIDTH, resources.getDimensionPixelSize(R.dimen.communal_widget_picker_desired_width));
        intent.putExtra(EXTRA_DESIRED_WIDGET_HEIGHT, resources.getDimensionPixelSize(R.dimen.communal_widget_picker_desired_height));
        CommunalWidgetCategories communalWidgetCategories = CommunalWidgetCategories.INSTANCE;
        intent.putExtra("categoryFilter", communalWidgetCategories.getIncludedCategories());
        intent.putExtra(EXTRA_CATEGORY_EXCLUSION_FILTER, communalWidgetCategories.getExcludedCategories());
        UserInfo userInfo = (UserInfo) communalEditModeViewModel.communalSettingsInteractor.getWorkProfileUserDisallowedByDevicePolicy().getValue();
        if (userInfo != null) {
            intent.putExtra(EXTRA_USER_ID_FILTER, CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(userInfo.id)));
        }
        intent.putExtra(EXTRA_UI_SURFACE_KEY, EXTRA_UI_SURFACE_VALUE);
        intent.putExtra(EXTRA_PICKER_TITLE, resources.getString(R.string.communal_widget_picker_title));
        intent.putExtra(EXTRA_PICKER_DESCRIPTION, resources.getString(R.string.communal_widget_picker_description));
        intent.putParcelableArrayListExtra(EXTRA_ADDED_APP_WIDGETS_KEY, arrayList);
        return intent;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public StateFlow getAddingWidgetDragAction() {
        return get_addingWidgetDragAction();
    }

    public final Flow getCanShowEditMode() {
        return this.canShowEditMode;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow getCommunalContent() {
        return this.communalContent;
    }

    public final Flow getHubTransitionOut() {
        return this.hubTransitionOut;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public StateFlow getReorderingWidgets() {
        return this._reorderingWidgets;
    }

    public final ResizeableItemFrameViewModel.Factory getResizeableItemFrameViewModelFactory() {
        return this.resizeableItemFrameViewModelFactory;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow getShouldShowEditModeLayout() {
        return this.shouldShowEditModeLayout;
    }

    public final Flow getShowDisclaimer() {
        return this.showDisclaimer;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow isCommunalContentVisible() {
        return this.isCommunalContentVisible;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    public final StateFlow isIdleOnCommunal() {
        return this.isIdleOnCommunal;
    }

    public final boolean isScreenRotationAllowed() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed();
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onAddWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        this.communalInteractor.addWidget(componentName, userHandle, num, widgetConfigurator);
        this.metricsLogger.logAddWidget(componentName.flattenToString(), num);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onAddWidgetDragAndDropEnd() {
        get_addingWidgetDragAction().setValue(Boolean.FALSE);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onAddWidgetDragAndDropStart() {
        get_addingWidgetDragAction().setValue(Boolean.TRUE);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onDeleteWidget(int i, String str, ComponentName componentName, int i2) {
        if (Intrinsics.areEqual(getSelectedKey().getValue(), str)) {
            setSelectedKey(null);
        }
        this.communalInteractor.deleteWidget(i);
        this.metricsLogger.logRemoveWidget(componentName.flattenToString(), i2);
    }

    public final void onDisclaimerDismissed() {
        this.communalInteractor.setDisclaimerDismissed();
    }

    public final Object onOpenWidgetPicker(Resources resources, Function1 function1, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(resources, function1, null), continuation);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgetCancel() {
        this._reorderingWidgets.setValue(Boolean.FALSE);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_CANCEL);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgetEnd() {
        this._reorderingWidgets.setValue(Boolean.FALSE);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_FINISH);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onReorderWidgetStart(String str) {
        setSelectedKey(str);
        this._reorderingWidgets.setValue(Boolean.TRUE);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_START);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onReorderWidgets(Map<Integer, Integer> map) {
        this.communalInteractor.updateWidgetOrder(map);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onResizeWidget(int i, int i2, Map<Integer, Integer> map, ComponentName componentName, int i3) {
        this.communalInteractor.resizeWidget(i, i2, map);
        this.metricsLogger.logResizeWidget(componentName.flattenToString(), i3, i2);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onScrollPositionUpdated(int i, int i2) {
        this.currentScrollIndex = i;
        this.currentScrollOffset = i2;
        if (((Boolean) this._reorderingWidgets.getValue()).booleanValue() || i2 == getSavedFirstScrollOffset()) {
            return;
        }
        setSelectedKey(null);
    }

    public final void setEditActivityShowing(boolean z) {
        this.communalInteractor.setEditActivityShowing(z);
    }

    public final void setEditModeOpen(boolean z) {
        this.communalInteractor.setEditModeOpen(z);
    }
}

package com.android.systemui.dreams.ui.viewmodel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.dreams.domain.interactor.DreamInteractor;
import com.android.systemui.dreams.shared.model.DreamAppModel;
import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.wm.shell.transition.Transitions;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamSwitcherDialogViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private static final Companion Companion;

    @Deprecated
    public static final String TAG = "DreamSwitcherDialogViewModel";
    private final ActivityStarter activityStarter;
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final DreamDialogController dialogController;
    private final DreamInteractor dreamInteractor;
    private final ReadOnlyProperty dreamItems$delegate;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DreamSwitcherDialogViewModel create(DreamDialogController dreamDialogController);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel$onDreamSelected$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ DreamItemUiModel $dream;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DreamItemUiModel dreamItemUiModel, Continuation continuation) {
            super(1, continuation);
            this.$dream = dreamItemUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return DreamSwitcherDialogViewModel.this.new AnonymousClass1(this.$dream, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DreamInteractor dreamInteractor = DreamSwitcherDialogViewModel.this.dreamInteractor;
                ComponentName componentName = this.$dream.getComponentName();
                UserHandle userHandle = DreamSwitcherDialogViewModel.this.userTracker.getUserHandle();
                this.label = 1;
                if (dreamInteractor.setActiveDream(componentName, userHandle, this) == coroutine_suspended) {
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DreamSwitcherDialogViewModel.class, "dreamItems", "getDreamItems()Ljava/util/List;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public DreamSwitcherDialogViewModel(Context context, DreamInteractor dreamInteractor, UserTracker userTracker, CoroutineDispatcher coroutineDispatcher, ActivityStarter activityStarter, DreamDialogController dreamDialogController) {
        super(2, null, true);
        this.context = context;
        this.dreamInteractor = dreamInteractor;
        this.userTracker = userTracker;
        this.bgDispatcher = coroutineDispatcher;
        this.activityStarter = activityStarter;
        this.dialogController = dreamDialogController;
        this.dreamItems$delegate = hydratedStateOf(FlowKt.mapLatest(dreamInteractor.getDreamState(), new DreamSwitcherDialogViewModel$dreamItems$2(this, null)), (Flow) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, $$delegatedProperties[0]);
    }

    public final List<DreamItemUiModel> getDreamItems() {
        return (List) this.dreamItems$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void onDreamSelected(DreamItemUiModel dreamItemUiModel) {
        if (!dreamItemUiModel.getActive()) {
            m6055enqueueOnActivatedScopehmvVkQg(new AnonymousClass1(dreamItemUiModel, null));
            return;
        }
        Log.d(TAG, "Dream is already active: " + dreamItemUiModel);
    }

    public final void onEditDreamClicked(DreamItemUiModel dreamItemUiModel) {
        Intent launchIntent;
        if (dreamItemUiModel.getSettingsActivity() != null) {
            launchIntent = new Intent().setComponent(dreamItemUiModel.getSettingsActivity());
        } else {
            DreamAppModel appInfo = dreamItemUiModel.getAppInfo();
            launchIntent = appInfo != null ? appInfo.getLaunchIntent() : null;
        }
        Intent intent = launchIntent;
        if (intent != null) {
            this.activityStarter.startActivityDismissingKeyguard(new ActivityStartOptions(intent, false, false, null, 0, null, null, false, null, null, Transitions.TRANSIT_END_RECENTS_TRANSITION, null));
            ((DreamOverlayContainerViewModel) this.dialogController).dismissDialog();
        } else {
            Log.e(TAG, "No launch intent found for dream: " + dreamItemUiModel);
        }
    }

    public final void onOpenSettingsClicked() {
        this.activityStarter.startActivityDismissingKeyguard(new ActivityStartOptions(new Intent("android.settings.DREAM_SETTINGS"), false, false, null, 0, null, null, false, null, null, Transitions.TRANSIT_END_RECENTS_TRANSITION, null));
        ((DreamOverlayContainerViewModel) this.dialogController).dismissDialog();
    }
}

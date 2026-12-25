package com.android.systemui.dreams.ui.viewmodel;

import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.data.repository.ContextualSetupRepository;
import com.android.systemui.dreams.ui.metrics.DreamSetupUiEvent;
import com.android.systemui.dreams.ui.viewmodel.DreamSetupEvent;
import com.android.systemui.plugins.ActivityStarter;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamSetupViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DreamSetupViewModel";
    private final ActivityStarter activityStarter;
    private final ContextualSetupRepository contextualSetupRepository;
    private final Lazy maxDismissCount$delegate;
    private final Resources resources;
    private final Lazy snoozeDuration$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DreamSetupViewModel(ActivityStarter activityStarter, ContextualSetupRepository contextualSetupRepository, Resources resources, UiEventLogger uiEventLogger) {
        this.activityStarter = activityStarter;
        this.contextualSetupRepository = contextualSetupRepository;
        this.resources = resources;
        this.uiEventLogger = uiEventLogger;
        DreamSetupViewModel$$ExternalSyntheticLambda0 dreamSetupViewModel$$ExternalSyntheticLambda0 = new DreamSetupViewModel$$ExternalSyntheticLambda0(0);
        dreamSetupViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxDismissCount$delegate = LazyKt__LazyJVMKt.lazy(dreamSetupViewModel$$ExternalSyntheticLambda0);
        DreamSetupViewModel$$ExternalSyntheticLambda0 dreamSetupViewModel$$ExternalSyntheticLambda02 = new DreamSetupViewModel$$ExternalSyntheticLambda0(1);
        dreamSetupViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.snoozeDuration$delegate = LazyKt__LazyJVMKt.lazy(dreamSetupViewModel$$ExternalSyntheticLambda02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMaxDismissCount() {
        return ((Number) this.maxDismissCount$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getSnoozeDuration-UwyO8pc, reason: not valid java name */
    public final long m5754getSnoozeDurationUwyO8pc() {
        return ((Duration) this.snoozeDuration$delegate.getValue()).rawValue;
    }

    public final void onEvent(DreamSetupEvent dreamSetupEvent) {
        if (dreamSetupEvent instanceof DreamSetupEvent.Dismiss) {
            Log.d(TAG, "User dismissed the setup flow.");
            this.uiEventLogger.log(DreamSetupUiEvent.DREAM_SETUP_DISMISSED);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DreamSetupViewModel$handleDismiss$1(this, null), 3);
        } else if (dreamSetupEvent instanceof DreamSetupEvent.NotNow) {
            Log.d(TAG, "User clicked 'Not now'.");
            this.uiEventLogger.log(DreamSetupUiEvent.DREAM_SETUP_SNOOZED);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DreamSetupViewModel$handleNotNow$1(this, null), 3);
        } else {
            if (!(dreamSetupEvent instanceof DreamSetupEvent.SetUp)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            Log.d(TAG, "User clicked 'Set up'.");
            this.uiEventLogger.log(DreamSetupUiEvent.DREAM_SETUP_TRIGGERED);
            this.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.DREAM_SETTINGS").addFlags(335544320), 0, (ActivityTransitionAnimator.Controller) null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements ViewModelProvider.Factory {
        private final ActivityStarter activityStarter;
        private final ContextualSetupRepository contextualSetupRepository;
        private final Resources resources;
        private final UiEventLogger uiEventLogger;

        public Factory(ActivityStarter activityStarter, ContextualSetupRepository contextualSetupRepository, Resources resources, UiEventLogger uiEventLogger) {
            this.activityStarter = activityStarter;
            this.contextualSetupRepository = contextualSetupRepository;
            this.resources = resources;
            this.uiEventLogger = uiEventLogger;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            if (cls.isAssignableFrom(DreamSetupViewModel.class)) {
                return new DreamSetupViewModel(this.activityStarter, this.contextualSetupRepository, this.resources, this.uiEventLogger);
            }
            Gson$$ExternalSyntheticBUOutline0.m(cls, "Unknown ViewModel class: ");
            return null;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return super.create(cls, creationExtras);
        }
    }
}

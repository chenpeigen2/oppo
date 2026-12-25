package com.android.systemui.dreams.ui.viewmodel;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.android.systemui.dreams.shared.model.DreamItemModel;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamSwitcherDialogViewModel$dreamItems$2 extends SuspendLambda implements Function2 {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ DreamSwitcherDialogViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel$dreamItems$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DreamPlaylistModel $it;
        int label;
        final /* synthetic */ DreamSwitcherDialogViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DreamPlaylistModel dreamPlaylistModel, DreamSwitcherDialogViewModel dreamSwitcherDialogViewModel, Continuation continuation) {
            super(2, continuation);
            this.$it = dreamPlaylistModel;
            this.this$0 = dreamSwitcherDialogViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DreamPlaylistModel dreamPlaylistModel = this.$it;
            DreamSwitcherDialogViewModel dreamSwitcherDialogViewModel = this.this$0;
            List<DreamItemModel> dreams = dreamPlaylistModel.getDreams();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dreams, 10));
            for (DreamItemModel dreamItemModel : dreams) {
                ComponentName componentName = dreamItemModel.getComponentName();
                CharSequence title = dreamItemModel.getTitle();
                CharSequence description = dreamItemModel.getDescription();
                Icon icon = dreamItemModel.getIcon();
                Drawable drawableLoadDrawableAsUser = icon != null ? icon.loadDrawableAsUser(dreamSwitcherDialogViewModel.context, dreamSwitcherDialogViewModel.userTracker.getUserId()) : null;
                Icon previewImage = dreamItemModel.getPreviewImage();
                Drawable drawableLoadDrawableAsUser2 = previewImage != null ? previewImage.loadDrawableAsUser(dreamSwitcherDialogViewModel.context, dreamSwitcherDialogViewModel.userTracker.getUserId()) : null;
                ComponentName settingsActivity = dreamItemModel.getSettingsActivity();
                ComponentName componentName2 = dreamItemModel.getComponentName();
                DreamItemModel activeDream = dreamPlaylistModel.getActiveDream();
                arrayList.add(new DreamItemUiModel(componentName, title, description, drawableLoadDrawableAsUser, drawableLoadDrawableAsUser2, settingsActivity, Intrinsics.areEqual(componentName2, activeDream != null ? activeDream.getComponentName() : null), dreamItemModel.getAppInfo()));
            }
            return arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSwitcherDialogViewModel$dreamItems$2(DreamSwitcherDialogViewModel dreamSwitcherDialogViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamSwitcherDialogViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DreamSwitcherDialogViewModel$dreamItems$2 dreamSwitcherDialogViewModel$dreamItems$2 = new DreamSwitcherDialogViewModel$dreamItems$2(this.this$0, continuation);
        dreamSwitcherDialogViewModel$dreamItems$2.L$0 = obj;
        return dreamSwitcherDialogViewModel$dreamItems$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamSwitcherDialogViewModel$dreamItems$2) create((DreamPlaylistModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DreamPlaylistModel dreamPlaylistModel = (DreamPlaylistModel) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineDispatcher coroutineDispatcher = this.this$0.bgDispatcher;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(dreamPlaylistModel, this.this$0, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(dreamPlaylistModel);
        this.L$1 = SpillingKt.nullOutSpilledVariable("DreamSwitcherDialogViewModel#toUiState");
        this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineDispatcher);
        this.L$3 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
        this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineDispatcher);
        this.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
        this.I$0 = 0;
        this.I$1 = 0;
        this.I$2 = 0;
        this.I$3 = 0;
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}

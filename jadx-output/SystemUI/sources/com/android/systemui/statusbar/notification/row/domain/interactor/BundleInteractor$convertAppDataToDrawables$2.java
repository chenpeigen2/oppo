package com.android.systemui.statusbar.notification.row.domain.interactor;

import com.android.systemui.statusbar.notification.row.data.model.AppData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class BundleInteractor$convertAppDataToDrawables$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<AppData> $filteredAppDataList;
    int label;
    final /* synthetic */ BundleInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor$convertAppDataToDrawables$2$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BundleInteractor.access$fetchAppIcon((BundleInteractor) this.receiver, (AppData) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleInteractor$convertAppDataToDrawables$2(BundleInteractor bundleInteractor, List list, Continuation continuation) {
        super(2, continuation);
        this.$filteredAppDataList = list;
        this.this$0 = bundleInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BundleInteractor$convertAppDataToDrawables$2(this.this$0, this.$filteredAppDataList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BundleInteractor$convertAppDataToDrawables$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.distinct(CollectionsKt___CollectionsKt.asSequence(this.$filteredAppDataList)), new AnonymousClass1(1, this.this$0, BundleInteractor.class, "fetchAppIcon", "fetchAppIcon(Lcom/android/systemui/statusbar/notification/row/data/model/AppData;)Landroid/graphics/drawable/Drawable;", 0)), 3));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}

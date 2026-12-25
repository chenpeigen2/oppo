package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OngoingActivityChipsViewModel$unrefinedChips$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipsViewModel$unrefinedChips$2(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingActivityChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OngoingActivityChipsViewModel$unrefinedChips$2 ongoingActivityChipsViewModel$unrefinedChips$2 = new OngoingActivityChipsViewModel$unrefinedChips$2(this.this$0, (Continuation) obj3);
        ongoingActivityChipsViewModel$unrefinedChips$2.L$0 = (MultipleOngoingActivityChipsModel) obj;
        ongoingActivityChipsViewModel$unrefinedChips$2.Z$0 = zBooleanValue;
        return ongoingActivityChipsViewModel$unrefinedChips$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            List<OngoingActivityChipModel.Active> active = multipleOngoingActivityChipsModel.getActive();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : active) {
                if (!((OngoingActivityChipModel.Active) obj2).isHidden) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() >= 2) {
                List<OngoingActivityChipModel.Active> active2 = multipleOngoingActivityChipsModel.getActive();
                OngoingActivityChipsViewModel ongoingActivityChipsViewModel = this.this$0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(active2, 10));
                for (OngoingActivityChipModel.Active activeCopy : active2) {
                    if (!activeCopy.isHidden) {
                        OngoingActivityChipsViewModel.Companion companion = OngoingActivityChipsViewModel.Companion;
                        ongoingActivityChipsViewModel.getClass();
                        if (activeCopy.getIcon() == null) {
                            continue;
                        } else {
                            OngoingActivityChipModel.Content content = activeCopy.getContent();
                            if (!(content instanceof OngoingActivityChipModel.Content.IconOnly) && !(content instanceof OngoingActivityChipModel.Content.Countdown)) {
                                if (!(content instanceof OngoingActivityChipModel.Content.Timer) && !(content instanceof OngoingActivityChipModel.Content.ShortTimeDelta) && !(content instanceof OngoingActivityChipModel.Content.Text) && !(content instanceof OngoingActivityChipModel.Content.TextVariants)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                                if (activeCopy.getIcon() != null) {
                                    activeCopy = activeCopy.copy(activeCopy.key, activeCopy.notificationKey, activeCopy.isScreenShareNotification, activeCopy.managingPackageName, activeCopy.isImportantForPrivacy, activeCopy.icon, OngoingActivityChipModel.Content.IconOnly.INSTANCE, activeCopy.colors, activeCopy.clickBehavior, activeCopy.transitionManager, activeCopy.isHidden, activeCopy.shouldAnimate, activeCopy.decorativeIcon, activeCopy.instanceId);
                                }
                            }
                        }
                    }
                    arrayList2.add(activeCopy);
                }
                return new MultipleOngoingActivityChipsModel(arrayList2, multipleOngoingActivityChipsModel.getOverflow(), multipleOngoingActivityChipsModel.getInactive());
            }
        }
        return multipleOngoingActivityChipsModel;
    }
}

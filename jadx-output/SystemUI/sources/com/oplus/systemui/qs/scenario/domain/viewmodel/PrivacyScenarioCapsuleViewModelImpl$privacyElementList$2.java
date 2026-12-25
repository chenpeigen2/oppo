package com.oplus.systemui.qs.scenario.domain.viewmodel;

import com.android.systemui.privacy.PrivacyType;
import com.oplus.systemui.privacy.dialog.PrivacyGroupElement;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PrivacyScenarioCapsuleViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = privacyScenarioCapsuleViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2 privacyScenarioCapsuleViewModelImpl$privacyElementList$2 = new PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2(this.this$0, continuation);
        privacyScenarioCapsuleViewModelImpl$privacyElementList$2.L$0 = obj;
        return privacyScenarioCapsuleViewModelImpl$privacyElementList$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PrivacyScenarioCapsuleViewModelImpl.updatePrivacyAppName$default(this.this$0, list, false, 2);
        this.this$0.getClass();
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        loop0: while (it.hasNext()) {
            Iterator<T> it2 = ((QSPrivacyDialogElement) it.next()).getPermGroupNames().iterator();
            while (it2.hasNext()) {
                String permGroupName = ((PrivacyGroupElement) it2.next()).getPermGroupName();
                if (Intrinsics.areEqual(permGroupName, PrivacyType.TYPE_CAMERA.getPermGroupName())) {
                    z = true;
                } else if (Intrinsics.areEqual(permGroupName, PrivacyType.TYPE_MICROPHONE.getPermGroupName())) {
                    z2 = true;
                } else if (Intrinsics.areEqual(permGroupName, PrivacyType.TYPE_LOCATION.getPermGroupName())) {
                    z3 = true;
                }
                if (z && z2 && z3) {
                    break loop0;
                }
            }
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (z) {
            listCreateListBuilder.add(PrivacyType.TYPE_CAMERA.getPermGroupName());
        }
        if (z2) {
            listCreateListBuilder.add(PrivacyType.TYPE_MICROPHONE.getPermGroupName());
        }
        if (z3) {
            listCreateListBuilder.add(PrivacyType.TYPE_LOCATION.getPermGroupName());
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        this.this$0._scenarioPermGroup.setValue(listBuild);
        PrivacyScenarioCapsuleViewModelImpl.updatePrivacyPermGroup$default(this.this$0, listBuild, false, 2);
        PrivacyScenarioCapsuleViewModelImpl.updateShowSpacer$default(this.this$0, listBuild, false, 2);
        return Unit.INSTANCE;
    }
}

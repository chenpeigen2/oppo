package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ ProducerScope f$2;

    public /* synthetic */ ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                NameData fullNameTag = this.f$1;
                ProducerScope producerScope = this.f$2;
                BuildScope buildScope = (BuildScope) obj;
                Events events = (Events) buildScope.applySpec(function1);
                String[] strArr = {"sendOutput"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
                    }
                }
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(2);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1.f$0 = producerScope;
                VarHandle.storeStoreFence();
                break;
            case 1:
                NameData fullNameTag2 = this.f$1;
                Function1 function12 = this.f$0;
                ProducerScope producerScope2 = this.f$2;
                BuildScope buildScope2 = (BuildScope) obj;
                String[] strArr2 = {"sendOutput"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag2 = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag2 instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
                    }
                }
                State state = (State) buildScope2.applySpec(function12);
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(3);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12.f$0 = producerScope2;
                VarHandle.storeStoreFence();
                break;
            case 2:
                Function1 function13 = this.f$0;
                NameData fullNameTag3 = this.f$1;
                ProducerScope producerScope3 = this.f$2;
                BuildScope buildScope3 = (BuildScope) obj;
                Events events2 = (Events) buildScope3.applyStateful(function13);
                String[] strArr3 = {"sendOutput"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag3 = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag3 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr3, "-")), ((FullNameTag) fullNameTag3).getOperatorName());
                    }
                }
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda13 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(6);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda13.f$0 = producerScope3;
                VarHandle.storeStoreFence();
                break;
            default:
                NameData fullNameTag4 = this.f$1;
                Function1 function14 = this.f$0;
                ProducerScope producerScope4 = this.f$2;
                BuildScope buildScope4 = (BuildScope) obj;
                String[] strArr4 = {"sendOutput"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag4 = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag4 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr4, "-")), ((FullNameTag) fullNameTag4).getOperatorName());
                    }
                }
                State state2 = (State) buildScope4.applyStateful(function14);
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda14 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(7);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda14.f$0 = producerScope4;
                VarHandle.storeStoreFence();
                break;
        }
        return null;
    }
}

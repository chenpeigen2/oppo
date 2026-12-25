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
public final /* synthetic */ class ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transactional f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ ProducerScope f$2;

    public /* synthetic */ ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Transactional transactional = this.f$0;
                NameData fullNameTag = this.f$1;
                ProducerScope producerScope = this.f$2;
                BuildScope buildScope = (BuildScope) obj;
                Events events = (Events) buildScope.sample(transactional);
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
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(4);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1.f$0 = producerScope;
                VarHandle.storeStoreFence();
                break;
            default:
                NameData fullNameTag2 = this.f$1;
                Transactional transactional2 = this.f$0;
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
                State state = (State) buildScope2.sample(transactional2);
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(5);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12.f$0 = producerScope2;
                VarHandle.storeStoreFence();
                break;
        }
        return null;
    }
}

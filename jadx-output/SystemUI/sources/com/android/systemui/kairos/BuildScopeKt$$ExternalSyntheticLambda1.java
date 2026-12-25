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
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        switch (this.$r8$classId) {
            case 0:
                NameData fullNameTag2 = this.f$0;
                CompletableDeferred completableDeferred = (CompletableDeferred) this.f$1;
                Function2 function2 = (Function2) this.f$2;
                EffectScope effectScope = (EffectScope) obj;
                String[] strArr = {"launch"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag2 = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag2 instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
                    }
                }
                effectScope.launch(EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, fullNameTag2, new BuildScopeKt$asyncEffect$job$1$1(completableDeferred, function2, null));
                break;
            default:
                NameData nameData = this.f$0;
                Events events = (Events) this.f$1;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$2;
                BuildScope buildScope = (BuildScope) obj;
                String[] strArr2 = {"nextOnly"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (!(nameData instanceof NameTaggingDisabled)) {
                    if (!(nameData instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
                    }
                } else {
                    fullNameTag = nameData;
                }
                Events eventsNextOnly = StateScopeKt.nextOnly(buildScope, fullNameTag, events);
                BuildScopeKt$$ExternalSyntheticLambda13 buildScopeKt$$ExternalSyntheticLambda13 = new BuildScopeKt$$ExternalSyntheticLambda13(3);
                buildScopeKt$$ExternalSyntheticLambda13.f$0 = ref$ObjectRef;
                VarHandle.storeStoreFence();
                break;
        }
        return null;
    }
}

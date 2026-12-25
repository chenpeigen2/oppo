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
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ Function2 f$1;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                NameData fullNameTag = this.f$0;
                Function2 function2 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                String[] strArr = {"asyncEvent"};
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
                break;
            case 1:
                NameData fullNameTag2 = this.f$0;
                Function2 function22 = this.f$1;
                BuildScope buildScope2 = (BuildScope) obj;
                String[] strArr2 = {"effect"};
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
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda34 = new BuildScopeKt$$ExternalSyntheticLambda34(4);
                buildScopeKt$$ExternalSyntheticLambda34.f$0 = function22;
                buildScopeKt$$ExternalSyntheticLambda34.f$1 = obj2;
                VarHandle.storeStoreFence();
                break;
            default:
                NameData fullNameTag3 = this.f$0;
                Function2 function23 = this.f$1;
                BuildScope buildScope3 = (BuildScope) obj;
                String[] strArr3 = {"effect"};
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
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda342 = new BuildScopeKt$$ExternalSyntheticLambda34(5);
                buildScopeKt$$ExternalSyntheticLambda342.f$0 = function23;
                buildScopeKt$$ExternalSyntheticLambda342.f$1 = obj2;
                VarHandle.storeStoreFence();
                break;
        }
        return null;
    }
}

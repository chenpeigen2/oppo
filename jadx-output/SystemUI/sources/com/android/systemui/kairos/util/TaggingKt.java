package com.android.systemui.kairos.util;

import android.os.Build;
import android.os.SystemProperties;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TaggingKt {
    public static final boolean TaggingEnabled;

    static {
        boolean z = false;
        if ((Build.IS_ENG || Build.IS_USERDEBUG) && SystemProperties.getBoolean("persist.debug.kairos_name_tagging", false)) {
            z = true;
        }
        TaggingEnabled = z;
    }

    public static final NameData appendNames(NameData nameData, String[] strArr, String str) {
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameData instanceof NameTaggingDisabled) {
            return nameData;
        }
        if (nameData instanceof FullNameTag) {
            return new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, str)), ((FullNameTag) nameData).getOperatorName());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final void forceInit(NameData nameData) {
        if (TaggingEnabled) {
            if (nameData instanceof FullNameTag) {
                ((FullNameTag) nameData).getName().getValue();
            } else {
                if (Intrinsics.areEqual(nameData, NameTaggingDisabled.INSTANCE)) {
                    return;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }
    }

    public static final NameTag map(NameTag nameTag, Function1 function1) {
        boolean z = TaggingEnabled;
        if (!z) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameTag instanceof PartialNameTag) {
            TaggingKt$$ExternalSyntheticLambda0 taggingKt$$ExternalSyntheticLambda0 = new TaggingKt$$ExternalSyntheticLambda0();
            taggingKt$$ExternalSyntheticLambda0.f$0 = function1;
            taggingKt$$ExternalSyntheticLambda0.f$1 = (PartialNameTag) nameTag;
            VarHandle.storeStoreFence();
            return new PartialNameTag(PartialNameTag.m5893constructorimpl(taggingKt$$ExternalSyntheticLambda0));
        }
        if (!(nameTag instanceof NameData)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        NameData nameData = (NameData) nameTag;
        if (!z) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameData instanceof NameTaggingDisabled) {
            return nameData;
        }
        if (nameData instanceof FullNameTag) {
            return new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AnonymousClass1(function1, nameData)), ((FullNameTag) nameData).getOperatorName());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final NameData mapName(NameData nameData, Function1 function1) {
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameData instanceof NameTaggingDisabled) {
            return nameData;
        }
        if (nameData instanceof FullNameTag) {
            return new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AnonymousClass1(function1, nameData)), ((FullNameTag) nameData).getOperatorName());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final NameTag nameTag(String str) {
        TaggingKt$$ExternalSyntheticLambda1 taggingKt$$ExternalSyntheticLambda1 = new TaggingKt$$ExternalSyntheticLambda1(1);
        taggingKt$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        return new PartialNameTag(PartialNameTag.m5893constructorimpl(taggingKt$$ExternalSyntheticLambda1));
    }

    public static final NameData plus(NameData nameData, Function0 function0) {
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameData instanceof NameTaggingDisabled) {
            return nameData;
        }
        if (!(nameData instanceof FullNameTag)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        FullNameTag fullNameTag = (FullNameTag) nameData;
        anonymousClass1.$block = fullNameTag;
        anonymousClass1.$this_mapName = function0;
        VarHandle.storeStoreFence();
        return new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) anonymousClass1), fullNameTag.getOperatorName());
    }

    public static final NameData toNameData(NameTag nameTag, String str) {
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameTag == null) {
            return new FullNameTag(LazyKt__LazyKt.lazyOf(str), str);
        }
        if (nameTag instanceof FullNameTag) {
            return (NameData) nameTag;
        }
        if (!(nameTag instanceof PartialNameTag)) {
            if (nameTag instanceof NameTaggingDisabled) {
                return (NameData) nameTag;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        TaggingKt$$ExternalSyntheticLambda1 taggingKt$$ExternalSyntheticLambda1 = new TaggingKt$$ExternalSyntheticLambda1(0);
        taggingKt$$ExternalSyntheticLambda1.f$0 = nameTag;
        VarHandle.storeStoreFence();
        return new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) taggingKt$$ExternalSyntheticLambda1), str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.util.TaggingKt$mapName$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Object $block;
        public final /* synthetic */ int $r8$classId = 1;
        public /* synthetic */ Object $this_mapName;

        public AnonymousClass1(Function1 function1, NameData nameData) {
            this.$block = function1;
            this.$this_mapName = nameData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    return (String) ((Function1) this.$block).invoke(((FullNameTag) ((NameData) this.$this_mapName)).getName().getValue());
                default:
                    return ((String) ((FullNameTag) this.$block).getName().getValue()) + "-" + ((Function0) this.$this_mapName).invoke();
            }
        }

        public /* synthetic */ AnonymousClass1() {
        }
    }

    public static final NameTag nameTag(Function0 function0) {
        return new PartialNameTag(PartialNameTag.m5893constructorimpl(function0));
    }

    public static final NameData plus(NameData nameData, String str) {
        String[] strArr = {str};
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameData instanceof NameTaggingDisabled) {
            return nameData;
        }
        if (nameData instanceof FullNameTag) {
            return new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}

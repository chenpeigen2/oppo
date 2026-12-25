package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ BuildScopeImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ NameData f$2;
    public /* synthetic */ KeyedEvents f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        Object objM5873presentae06X6M;
        BuildScopeImpl buildScopeImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        NameData nameData = this.f$2;
        KeyedEvents keyedEvents = this.f$3;
        Map map = (Map) obj2;
        ((Integer) obj3).getClass();
        BuildScopeImpl buildScopeImplAccess$reenterBuildScope = BuildScopeImplKt.access$reenterBuildScope((EvalScope) obj, buildScopeImpl, coroutineScope);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
            if (objM5871unboximpl == Maybe.MissingValue.INSTANCE) {
                objM5873presentae06X6M = Maybe.Companion.m5872getAbsentf9iE5qs();
            } else {
                Maybe.Companion companion = Maybe.Companion;
                Function1 function1 = (Function1) objM5871unboximpl;
                boolean z = TaggingKt.TaggingEnabled;
                if (!z) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                    BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 = new BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1(1);
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_mapName = nameData;
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$k$inlined = key2;
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_run$inlined = buildScopeImplAccess$reenterBuildScope;
                    VarHandle.storeStoreFence();
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1), ((FullNameTag) nameData).getOperatorName());
                }
                Events events = keyedEvents.get(key2);
                String[] strArr = {"newEnd"};
                if (!z) {
                    fullNameTag2 = NameTaggingDisabled.INSTANCE;
                } else if (fullNameTag instanceof NameTaggingDisabled) {
                    fullNameTag2 = fullNameTag;
                } else {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
                }
                objM5873presentae06X6M = companion.m5873presentae06X6M(function1.invoke(buildScopeImplAccess$reenterBuildScope.childBuildScope(StateScopeImplKt.skipNextUnsafe(events, fullNameTag2), fullNameTag)));
            }
            linkedHashMap.put(key, new Maybe(objM5873presentae06X6M));
        }
        return linkedHashMap;
    }
}

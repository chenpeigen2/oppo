package com.android.systemui.kairos.util;

import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaggingKt$appendNames$$inlined$mapName$1 implements Function0 {
    public final /* synthetic */ String[] $names$inlined;
    public final /* synthetic */ String $separator$inlined;
    public final /* synthetic */ NameData $this_mapName;

    public TaggingKt$appendNames$$inlined$mapName$1(NameData nameData, String[] strArr, String str) {
        this.$this_mapName = nameData;
        this.$names$inlined = strArr;
        this.$separator$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m((String) ((FullNameTag) this.$this_mapName).getName().getValue());
        for (String str : this.$names$inlined) {
            sbM.append(this.$separator$inlined);
            sbM.append(str);
        }
        return sbM.toString();
    }
}

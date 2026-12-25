package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.customize.data.SepTileType;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SepMoreTileConfigRepository$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SepMoreTileConfigRepository f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SepMoreTileConfigRepository sepMoreTileConfigRepository = this.f$0;
        switch (i) {
            case 0:
                Map map = sepMoreTileConfigRepository.typeToTileSpecs;
                List list = (List) (map != null ? map : null).get(SepTileType.RECOMMEND);
                if (list == null) {
                    break;
                }
                break;
            case 1:
                Map map2 = sepMoreTileConfigRepository.typeToTileSpecs;
                List list2 = (List) (map2 != null ? map2 : null).get(SepTileType.CONNECTIVITY);
                if (list2 == null) {
                    break;
                }
                break;
            case 2:
                Map map3 = sepMoreTileConfigRepository.typeToTileSpecs;
                List list3 = (List) (map3 != null ? map3 : null).get(SepTileType.DISPLAY);
                if (list3 == null) {
                    break;
                }
                break;
            default:
                Map map4 = sepMoreTileConfigRepository.typeToTileSpecs;
                List list4 = (List) (map4 != null ? map4 : null).get(SepTileType.TOOLS);
                if (list4 == null) {
                    break;
                }
                break;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}

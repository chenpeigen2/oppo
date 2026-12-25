package com.android.systemui.scene.session.ui.composable;

import com.android.systemui.scene.session.ui.composable.SaveableSessionImpl;
import com.android.systemui.util.kotlin.MapUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return new SaveableSessionImpl(MapUtilsKt.mapValuesNotNullTo((Map) obj, new LinkedHashMap(), new SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda1(1)), 2);
            default:
                Map.Entry entry = (Map.Entry) obj;
                Object value = entry.getValue();
                if (value != null) {
                    return new SaveableSessionImpl.StorageEntry.Unrestored(value);
                }
                return null;
        }
    }
}

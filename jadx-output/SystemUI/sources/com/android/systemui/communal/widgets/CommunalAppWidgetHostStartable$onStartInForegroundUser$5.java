package com.android.systemui.communal.widgets;

import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class CommunalAppWidgetHostStartable$onStartInForegroundUser$5 extends AdaptedFunctionReference implements Function3 {
    public static final CommunalAppWidgetHostStartable$onStartInForegroundUser$5 INSTANCE = new CommunalAppWidgetHostStartable$onStartInForegroundUser$5();

    public CommunalAppWidgetHostStartable$onStartInForegroundUser$5() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), (List) obj2);
    }
}

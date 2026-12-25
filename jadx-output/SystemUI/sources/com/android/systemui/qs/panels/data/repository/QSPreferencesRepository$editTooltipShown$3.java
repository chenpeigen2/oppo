package com.android.systemui.qs.panels.data.repository;

import android.content.pm.UserInfo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class QSPreferencesRepository$editTooltipShown$3 extends AdaptedFunctionReference implements Function3 {
    public static final QSPreferencesRepository$editTooltipShown$3 INSTANCE = new QSPreferencesRepository$editTooltipShown$3();

    public QSPreferencesRepository$editTooltipShown$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((Unit) obj, (UserInfo) obj2);
    }
}

package com.android.systemui.wallpapers.data.repository;

import com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5 extends AdaptedFunctionReference implements Function4 {
    public static final WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5 INSTANCE = new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5();

    public WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        WallpaperRepositoryImpl.Companion companion = WallpaperRepositoryImpl.Companion;
        return new Triple((Unit) obj, (Unit) obj2, (Unit) obj3);
    }
}

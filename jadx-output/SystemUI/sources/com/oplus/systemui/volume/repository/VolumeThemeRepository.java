package com.oplus.systemui.volume.repository;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.VectorDrawable;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeThemeRepository {
    private final Context context;
    public boolean isLegacyAccessoryButtonBgReplaced;
    public boolean isOS17AccessoryButtonBgReplaced;
    public boolean isSettingButtonBgReplaced;
    public boolean isVolumeFromTheme;
    private final List<Triple<Integer, Function1, Class<? extends Drawable>>> themeSourceStates;

    public VolumeThemeRepository(Context context) {
        this.context = context;
        this.isVolumeFromTheme = context.getResources().getBoolean(R.bool.volume_from_theme);
        Integer numValueOf = Integer.valueOf(R.drawable.systemui_icon_volume_app_adjust_bg_os17);
        VolumeThemeRepository$$ExternalSyntheticLambda0 volumeThemeRepository$$ExternalSyntheticLambda0 = new VolumeThemeRepository$$ExternalSyntheticLambda0(0);
        volumeThemeRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Triple triple = new Triple(numValueOf, volumeThemeRepository$$ExternalSyntheticLambda0, GradientDrawable.class);
        Integer numValueOf2 = Integer.valueOf(R.drawable.systemui_icon_volume_app_adjust_bg);
        VolumeThemeRepository$$ExternalSyntheticLambda0 volumeThemeRepository$$ExternalSyntheticLambda02 = new VolumeThemeRepository$$ExternalSyntheticLambda0(1);
        volumeThemeRepository$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Triple triple2 = new Triple(numValueOf2, volumeThemeRepository$$ExternalSyntheticLambda02, GradientDrawable.class);
        Integer numValueOf3 = Integer.valueOf(R.drawable.systemui_icon_volume_settings_system_button);
        VolumeThemeRepository$$ExternalSyntheticLambda0 volumeThemeRepository$$ExternalSyntheticLambda03 = new VolumeThemeRepository$$ExternalSyntheticLambda0(2);
        volumeThemeRepository$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.themeSourceStates = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{triple, triple2, new Triple(numValueOf3, volumeThemeRepository$$ExternalSyntheticLambda03, VectorDrawable.class)});
        refreshThemeDrawableState();
    }

    public final Drawable getAccessoryButtonThemeDrawable() {
        boolean z = this.isOS17AccessoryButtonBgReplaced;
        Context context = this.context;
        Drawable drawable = z ? context.getDrawable(R.drawable.systemui_icon_volume_app_adjust_bg_os17) : context.getDrawable(R.drawable.systemui_icon_volume_app_adjust_bg);
        if (drawable != null) {
            return drawable.mutate();
        }
        return null;
    }

    public final boolean isDefaultTheme() {
        return (this.isVolumeFromTheme || this.isOS17AccessoryButtonBgReplaced || this.isLegacyAccessoryButtonBgReplaced || this.isSettingButtonBgReplaced) ? false : true;
    }

    public final void refreshThemeDrawableState() {
        Iterator<T> it = this.themeSourceStates.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            int iIntValue = ((Number) triple.component1()).intValue();
            Function1 function1 = (Function1) triple.component2();
            Class cls = (Class) triple.component3();
            Drawable drawable = this.context.getDrawable(iIntValue);
            function1.invoke(Boolean.valueOf((drawable == null || drawable.getClass().equals(cls)) ? false : true));
        }
        this.isVolumeFromTheme = this.context.getResources().getBoolean(R.bool.volume_from_theme);
    }

    public final void setVolumeFromTheme(boolean z) {
        this.isVolumeFromTheme = z;
    }
}

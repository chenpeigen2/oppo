package com.android.systemui.accessibility.floatingmenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuFadeEffectInfo {
    public final boolean isFadeEffectEnabled;
    public final float opacity;

    public MenuFadeEffectInfo(boolean z, float f) {
        this.isFadeEffectEnabled = z;
        this.opacity = f;
    }

    public final MenuFadeEffectInfo copy(boolean z, float f) {
        return new MenuFadeEffectInfo(z, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuFadeEffectInfo)) {
            return false;
        }
        MenuFadeEffectInfo menuFadeEffectInfo = (MenuFadeEffectInfo) obj;
        return this.isFadeEffectEnabled == menuFadeEffectInfo.isFadeEffectEnabled && Float.compare(this.opacity, menuFadeEffectInfo.opacity) == 0;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public final int hashCode() {
        return Float.hashCode(this.opacity) + (Boolean.hashCode(this.isFadeEffectEnabled) * 31);
    }

    public String toString() {
        return "MenuFadeEffectInfo(isFadeEffectEnabled=" + this.isFadeEffectEnabled + ", opacity=" + this.opacity + ")";
    }
}

package com.android.systemui.qs.external;

import android.content.ComponentName;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TileServiceKey {
    public static final Companion Companion = new Companion();
    private final ComponentName componentName;
    private final String string;
    public final int user;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final TileServiceKey fromStringKey(String str) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{UserA11yQsShortcutsRepository.SETTING_SEPARATOR}, 2, 2);
            if (listSplit$default.size() != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString((String) listSplit$default.get(0));
            componentNameUnflattenFromString.getClass();
            return new TileServiceKey(componentNameUnflattenFromString, Integer.parseInt((String) listSplit$default.get(1)));
        }
    }

    public TileServiceKey(ComponentName componentName, int i) {
        this.componentName = componentName;
        this.user = i;
        this.string = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, componentName.flattenToString(), UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final TileServiceKey copy(ComponentName componentName, int i) {
        return new TileServiceKey(componentName, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileServiceKey)) {
            return false;
        }
        TileServiceKey tileServiceKey = (TileServiceKey) obj;
        return Intrinsics.areEqual(this.componentName, tileServiceKey.componentName) && this.user == tileServiceKey.user;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final int getUser() {
        return this.user;
    }

    public final int hashCode() {
        return Integer.hashCode(this.user) + (this.componentName.hashCode() * 31);
    }

    public String toString() {
        return this.string;
    }
}

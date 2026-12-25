package com.coui.appcompat.cardlist;

import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUICardSupportInterface;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUICardListHelper {
    public static int getPositionInGroup(Preference preference) {
        PreferenceGroup parent = preference.getParent();
        int i = 0;
        if (parent == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < parent.getPreferenceCount(); i2++) {
            Preference preference2 = parent.getPreference(i2);
            if (preference2.mVisible) {
                arrayList.add(preference2);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            if (preference == arrayList.get(i3)) {
                i = i3;
                break;
            }
            i3++;
        }
        Object obj = i > 0 ? (Preference) arrayList.get(i - 1) : null;
        Object obj2 = i < size - 1 ? (Preference) arrayList.get(i + 1) : null;
        int i4 = (obj == null || (!(parent instanceof PreferenceScreen) ? !(obj instanceof PreferenceCategory) : (obj instanceof COUICardSupportInterface) && ((COUICardSupportInterface) obj).isSupportCardUse())) ? 1 : 2;
        return (obj2 == null || (!(parent instanceof PreferenceScreen) ? !(obj2 instanceof PreferenceCategory) : (obj2 instanceof COUICardSupportInterface) && ((COUICardSupportInterface) obj2).isSupportCardUse())) ? i4 == 1 ? 4 : 3 : i4;
    }

    public static void setItemCardBackground(int i, View view) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setPositionInGroup(i);
        }
    }

    public static int getPositionInGroup(int i, int i2) {
        if (i == 1) {
            return 4;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2 == i - 1 ? 3 : 2;
    }
}

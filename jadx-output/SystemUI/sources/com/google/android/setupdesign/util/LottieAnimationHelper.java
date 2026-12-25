package com.google.android.setupdesign.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.Log;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.SimpleColorFilter;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.log.table.TableChange;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LottieAnimationHelper {
    public static LottieAnimationHelper instance;
    public final Map<String, Integer> colorResourceMapping = new HashMap();

    public static LottieAnimationHelper get() {
        if (instance == null) {
            instance = new LottieAnimationHelper();
        }
        return instance;
    }

    public final void applyColor(Context context, LottieAnimationView lottieAnimationView, List list) {
        int iIntValue;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            if (strArrSplit.length != 2) {
                Log.w("LottieAnimationHelper", "incorrect format customization, value=".concat(str));
            } else if (strArrSplit[1].charAt(0) == '#') {
                try {
                    map.put(new KeyPath(TableChange.IS_INITIAL_PREFIX, strArrSplit[0], TableChange.IS_INITIAL_PREFIX), Integer.valueOf(Color.parseColor(strArrSplit[1])));
                } catch (IllegalArgumentException unused) {
                    Log.e("LottieAnimationHelper", "Unknown color, value=".concat(str));
                }
            } else if (strArrSplit[1].charAt(0) == '@') {
                if (this.colorResourceMapping.containsKey(strArrSplit[1])) {
                    iIntValue = this.colorResourceMapping.get(strArrSplit[1]).intValue();
                } else {
                    int identifier = context.getResources().getIdentifier(strArrSplit[1].substring(1), LauncherMessenger.KEY_COLOR, context.getPackageName());
                    this.colorResourceMapping.put(strArrSplit[1], Integer.valueOf(identifier));
                    iIntValue = identifier;
                }
                try {
                    map.put(new KeyPath(TableChange.IS_INITIAL_PREFIX, strArrSplit[0], TableChange.IS_INITIAL_PREFIX), Integer.valueOf(context.getResources().getColor(iIntValue, null)));
                } catch (Resources.NotFoundException unused2) {
                    Log.e("LottieAnimationHelper", "Resource Not found, resource value=".concat(str));
                }
            } else {
                Log.w("LottieAnimationHelper", "incorrect format customization, value=".concat(str));
            }
        }
        for (KeyPath keyPath : map.keySet()) {
            lottieAnimationView.addValueCallback(keyPath, (KeyPath) LottieProperty.COLOR_FILTER, new LottieValueCallback(new SimpleColorFilter(((Integer) map.get(keyPath)).intValue())));
        }
    }
}

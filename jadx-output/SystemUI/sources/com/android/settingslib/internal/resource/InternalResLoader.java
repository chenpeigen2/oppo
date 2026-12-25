package com.android.settingslib.internal.resource;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.window.reflection.WindowExtensionsConstants;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InternalResLoader {
    public static volatile Resources sApplicationResource;
    public static final Set sResTypeSet;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("anim");
        hashSet.add("animator");
        hashSet.add("array");
        hashSet.add("attr");
        hashSet.add("bool");
        hashSet.add(LauncherMessenger.KEY_COLOR);
        hashSet.add("dimen");
        hashSet.add(PresentationLockIconView.DRAWABLE_DEF_TYPE);
        hashSet.add("fraction");
        hashSet.add(PictorialAppInfo.ID);
        hashSet.add("integer");
        hashSet.add("interpolator");
        hashSet.add(WindowExtensionsConstants.LAYOUT_PACKAGE);
        hashSet.add("menu");
        hashSet.add("mipmap");
        hashSet.add("plurals");
        hashSet.add("raw");
        hashSet.add("string");
        hashSet.add(PictorialAppInfo.STYLE);
        hashSet.add("styleable");
        hashSet.add("transition");
        hashSet.add("xml");
        sResTypeSet = Collections.unmodifiableSet(hashSet);
    }

    public static void checkSuccess(int i, String str) {
        if (i <= 0) {
            Log.e("InternalResLoader", "getInterResId: the resource of " + str + " id is 0, get failed, please check your res name!!!!!!!!");
        }
    }

    public static Object getInternalResId(Resources resources, String str) throws IllegalAccessException, IllegalArgumentException {
        int[] iArr;
        if (TextUtils.isEmpty(str)) {
            return new Integer(-1);
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        if (length >= 3 && "R".equals(strArrSplit[length - 3])) {
            int i = length - 2;
            if (sResTypeSet.contains(strArrSplit[i])) {
                int i2 = length - 1;
                if (!TextUtils.isEmpty(strArrSplit[i2])) {
                    String str2 = strArrSplit[i];
                    String str3 = strArrSplit[i2];
                    if (!"styleable".equals(str2)) {
                        int internalId = InternalResourceLoadImpl.getInternalId(resources, str2, str3);
                        Integer numValueOf = Integer.valueOf(internalId);
                        checkSuccess(internalId, str);
                        return numValueOf;
                    }
                    if (str3.contains("_")) {
                        int internalId2 = InternalResourceLoadImpl.getInternalId(resources, "styleable", str3);
                        Integer numValueOf2 = Integer.valueOf(internalId2);
                        checkSuccess(internalId2, str);
                        return numValueOf2;
                    }
                    Object identifierByReflect = InternalResourceLoadImpl.getIdentifierByReflect(str3, "styleable");
                    if (identifierByReflect != null) {
                        iArr = (int[]) identifierByReflect;
                    } else {
                        Log.w("InternalResourceLoad", "getStyleableAttrIndex, get index fail! name = ".concat(str3));
                        iArr = null;
                    }
                    if (iArr.length == 0) {
                        Log.e("InternalResLoader", "getInterResId: the lengthd of styleable attribute array of " + str + " is 0, get failed, please check your res name!!!!!!");
                    }
                    return iArr;
                }
            }
        }
        return new Integer(-1);
    }

    public static int getInternalResIdAsInt(Context context, String str) throws IllegalAccessException, IllegalArgumentException {
        Object internalResId = getInternalResId(getResource(context), str);
        if (internalResId instanceof Integer) {
            return ((Integer) internalResId).intValue();
        }
        return -1;
    }

    public static Resources getResource(Context context) {
        Context applicationContext;
        if (context == null) {
            return sApplicationResource;
        }
        if (sApplicationResource == null) {
            synchronized (InternalResLoader.class) {
                try {
                    if (sApplicationResource == null && (applicationContext = context.getApplicationContext()) != null) {
                        sApplicationResource = applicationContext.getResources();
                    }
                } finally {
                }
            }
        }
        return context.getResources();
    }

    public static Object getInternalResId(Context context, String str) {
        return getInternalResId(getResource(context), str);
    }
}

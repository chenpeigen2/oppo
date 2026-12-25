package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SurfaceData {
    public static SurfaceData mSurfaceData;
    public Context mContext;
    public ArrayList mStyle;
    public String mSurfaceColorEnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StyleItem {
        public int mAnimRes;
        public int mImage;
        public String mKey;
        public int mPreview;
        public int mText;

        public int getAnimRes() {
            return this.mAnimRes;
        }

        public int getImage() {
            return this.mImage;
        }

        public String getKey() {
            return this.mKey;
        }

        public int getPreview() {
            return this.mPreview;
        }

        public int getText() {
            return this.mText;
        }
    }

    public static SurfaceData getInstance(Context context) {
        if (mSurfaceData == null) {
            SurfaceData surfaceData = new SurfaceData();
            surfaceData.mStyle = new ArrayList();
            surfaceData.mContext = context.getApplicationContext();
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.aod_surface_styles);
            for (int i = 0; i < typedArrayObtainTypedArray.length(); i += 5) {
                StyleItem styleItem = new StyleItem();
                styleItem.mKey = typedArrayObtainTypedArray.getString(i);
                styleItem.mImage = typedArrayObtainTypedArray.getResourceId(i + 1, -1);
                styleItem.mText = typedArrayObtainTypedArray.getResourceId(i + 2, -1);
                styleItem.mPreview = typedArrayObtainTypedArray.getResourceId(i + 3, -1);
                styleItem.mAnimRes = typedArrayObtainTypedArray.getResourceId(i + 4, -1);
                surfaceData.mStyle.add(styleItem);
            }
            typedArrayObtainTypedArray.recycle();
            mSurfaceData = surfaceData;
        }
        return mSurfaceData;
    }

    public StyleItem getDefaultStyle() {
        return getStyleInner(AodConstants.getDefaultCurvedDisplayNotiColor(this.mContext));
    }

    public final StyleItem getStyleInner(String str) {
        ArrayList arrayList = this.mStyle;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            StyleItem styleItem = (StyleItem) obj;
            if (TextUtils.equals(styleItem.getKey(), str)) {
                return styleItem;
            }
        }
        return null;
    }

    public ArrayList<StyleItem> getSurfaceStyleList() {
        return this.mStyle;
    }

    public final void initData() {
        this.mSurfaceColorEnable = MultiUserContentHelper.getSecureStringValue(this.mContext, "oplus_customize_comm_incallui_curved_display_notification_color", OsBinderCacheUtils.getCurrentUserId());
    }
}

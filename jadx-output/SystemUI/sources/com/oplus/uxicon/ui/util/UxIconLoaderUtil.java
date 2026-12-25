package com.oplus.uxicon.ui.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.os.OplusBuild;
import com.oplus.theme.OplusThemeUtil;
import com.oplus.uxicon.helper.IconConfigParser;
import com.oplus.uxicon.ui.res.ConfigurationNative;
import com.oplus.uxicon.ui.util.OplusUxDrawableMappingHelper;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.SAXParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UxIconLoaderUtil {
    public static volatile UxIconLoaderUtil o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public UxIconLoaderUtil() {
        FileInputStream fileInputStream;
        new ArrayList();
        new ArrayList();
        List list = OplusUxDrawableMappingHelper.a;
        synchronized (OplusUxDrawableMappingHelper.class) {
            if (OplusUxDrawableMappingHelper.b) {
                return;
            }
            Log.d("OplusUxDrawableMappingHelper", "start parsePackMapping");
            ?? r1 = 0;
            r1 = 0;
            try {
                try {
                    try {
                        fileInputStream = new FileInputStream(new File(OplusThemeUtil.SYSTEM_THEME_DEFAULT_PATH, "drawableMapping.xml"));
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = r1;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                r1 = "parsePackMapping input error";
                Log.e("OplusUxDrawableMappingHelper", "parsePackMapping input error");
            }
            try {
                List list2 = OplusUxDrawableMappingHelper.a;
                ((ArrayList) list2).clear();
                SAXParserFactory.newInstance().newSAXParser().parse(fileInputStream, new OplusUxDrawableMappingHelper.MappingXmlHandler());
                fileInputStream.close();
                OplusUxDrawableMappingHelper.b = true;
                StringBuilder sb = new StringBuilder("parsePackMapping success--->size:");
                ArrayList arrayList = (ArrayList) list2;
                sb.append(arrayList.size());
                Log.d("OplusUxDrawableMappingHelper", sb.toString());
                fileInputStream.close();
                r1 = arrayList;
            } catch (Exception unused3) {
                r1 = fileInputStream;
                Log.e("OplusUxDrawableMappingHelper", "parsePackMapping parseXml error");
                if (r1 != 0) {
                    r1.close();
                    r1 = r1;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream == null) {
                    throw th;
                }
                try {
                    fileInputStream.close();
                } catch (Exception unused4) {
                    Log.e("OplusUxDrawableMappingHelper", "parsePackMapping input error");
                }
                throw th;
            }
        }
    }

    public static Drawable getUxDrawableWithMaxSizeIcon(Context context, Drawable drawable, int i) {
        float integer;
        if (drawable == null || context == null || context.getResources() == null) {
            StringBuilder sb = new StringBuilder("getUxDrawableWithMaxSizeIcon maybe null: ");
            sb.append(drawable == null);
            sb.append("   ");
            sb.append(context == null);
            Log.e("UxIconLoaderUtil", sb.toString());
            return drawable;
        }
        if (i <= 0) {
            Log.e("UxIconLoaderUtil", "getUxDrawableWithMaxSizeIcon size <= 0");
            return drawable;
        }
        Resources resources = context.getResources();
        try {
            long themeChangedFlags = ConfigurationNative.getThemeChangedFlags(resources.getConfiguration());
            StringBuilder sb2 = new StringBuilder("getUxDrawableWithMaxSizeIcon iconConfig use third theme:");
            long j = 16 & themeChangedFlags;
            if (j != 0) {
                z = false;
            }
            sb2.append(z);
            Log.e("UxIconLoaderUtil", sb2.toString());
            if (j == 0) {
                UxScreenUtil.initUxScreenInfo(context);
                if (IconConfigParser.parserConfig(resources, Long.valueOf(ConfigurationNative.getUxIconConfig(resources.getConfiguration()))) == null) {
                    Log.e("UxIconLoaderUtil", "getUxDrawableWithMaxSizeIcon iconConfig is null");
                    return drawable;
                }
                integer = (context.getResources().getInteger(UxScreenUtil.sFgSizeEndId) * 1.0f) / r0.getIconSize();
            } else {
                if (OplusBuild.getOplusOSVERSION() < 27) {
                    Log.e("UxIconLoaderUtil", "getUxDrawableWithMaxSizeIcon coloros version < 13.1");
                    return drawable;
                }
                long j2 = (themeChangedFlags >>> 32) & 65535;
                if (j2 == 0) {
                    j2 = 5600;
                }
                integer = 6600.0f / j2;
            }
            Log.d("UxIconLoaderUtil", "getUxDrawableWithMaxSizeIcon size: " + i + "   iconScale:" + integer);
            Rect bounds = drawable.getBounds();
            float f = (float) i;
            int i2 = (int) (f * integer);
            drawable.setBounds(0, 0, i2, i2);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f2 = ((1.0f - integer) * f) / 2.0f;
            canvas.translate(f2, f2);
            drawable.draw(canvas);
            drawable.setBounds(bounds);
            return new BitmapDrawable(resources, bitmapCreateBitmap);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getUxDrawableWithMaxSizeIcon error:"), "UxIconLoaderUtil");
            return drawable;
        }
    }

    public void setDarkFilterToDrawable(Drawable drawable) {
    }

    public void setEnableDarkMode(boolean z) {
    }
}

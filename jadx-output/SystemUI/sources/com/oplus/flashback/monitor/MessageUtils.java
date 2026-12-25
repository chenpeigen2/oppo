package com.oplus.flashback.monitor;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.MessageStub;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MessageUtils {
    public static final Map TEMPLATE;

    static {
        HashMap map = new HashMap();
        TEMPLATE = map;
        map.put(0, 0);
        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);
        map.put(4, 4);
        map.put(5, 5);
        map.put(6, 6);
        map.put(7, 7);
        map.put(8, 8);
    }

    public static Bitmap drawable2Bitmap(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Drawable drawableNewDrawable = drawable.getConstantState().newDrawable();
        try {
            if (drawableNewDrawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawableNewDrawable;
                if (bitmapDrawable.getBitmap() != null) {
                    return bitmapDrawable.getBitmap();
                }
            }
            Bitmap bitmapCreateBitmap = (drawableNewDrawable.getIntrinsicWidth() <= 0 || drawableNewDrawable.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawableNewDrawable.getIntrinsicWidth(), drawableNewDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled() && bitmapCreateBitmap.getNativeInstance() != 0) {
                LogUtils.d("MessageUtils", "drawable2Bitmap bitmap width : " + bitmapCreateBitmap.getWidth() + " height : " + bitmapCreateBitmap.getHeight());
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableNewDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawableNewDrawable.draw(canvas);
            }
            return bitmapCreateBitmap;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("drawable2Bitmap exception : "), "MessageUtils");
            return null;
        }
    }

    public static int getBackgroundColor(ViewState viewState, int i) throws Resources.NotFoundException {
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if (viewFindViewById == null) {
                return -855310;
            }
            int color = ((viewFindViewById instanceof RelativeLayout) || (viewFindViewById instanceof LinearLayout)) ? viewFindViewById.getResources().getColor(R.color.flash_item_background_color, viewFindViewById.getContext().getTheme()) : -855310;
            if ((viewFindViewById instanceof Button) || (viewFindViewById instanceof ImageButton)) {
                color = viewFindViewById.getResources().getColor(R.color.flash_item_button_background_color, viewFindViewById.getContext().getTheme());
            }
            Drawable background = viewFindViewById.getBackground();
            return background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : color;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getColor exception viewId: ", " exception="), "MessageUtils");
            return -855310;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] getBitmapByte(android.graphics.Bitmap r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6.isRecycled()
            r1 = 0
            if (r0 != 0) goto L4f
            long r2 = r6.getNativeInstance()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L4f
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            r0.<init>()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r3 = 100
            r6.compress(r2, r3, r0)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r0.flush()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            byte[] r6 = r0.toByteArray()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r0.close()     // Catch: java.io.IOException -> L28
            return r6
        L28:
            r0 = move-exception
            r0.printStackTrace()
            return r6
        L2d:
            r6 = move-exception
            r1 = r0
            goto L44
        L30:
            r6 = move-exception
            goto L36
        L32:
            r6 = move-exception
            goto L44
        L34:
            r6 = move-exception
            r0 = r1
        L36:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.io.IOException -> L3f
            goto L4f
        L3f:
            r6 = move-exception
            r6.printStackTrace()
            goto L4f
        L44:
            if (r1 == 0) goto L4e
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L4e
        L4a:
            r0 = move-exception
            r0.printStackTrace()
        L4e:
            throw r6
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.monitor.MessageUtils.getBitmapByte(android.graphics.Bitmap):byte[]");
    }

    public static String getButtonContent(ViewState viewState, int i) {
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if (viewFindViewById instanceof Button) {
                return ((Button) viewFindViewById).getText().toString();
            }
            return null;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getButtonText exception viewId: ", " exception="), "MessageUtils");
            return null;
        }
    }

    public static int getButtonContentColor(ViewState viewState, int i) {
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if (viewFindViewById instanceof Button) {
                return ((Button) viewFindViewById).getCurrentTextColor();
            }
            return -1;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getButtonContentColor exception viewId: ", " exception="), "MessageUtils");
            return -1;
        }
    }

    public static synchronized byte[] getButtonImage(ViewState viewState, int i) {
        Bitmap bitmapDrawable2Bitmap;
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if ((viewFindViewById instanceof ImageButton) && (bitmapDrawable2Bitmap = drawable2Bitmap(((ImageButton) viewFindViewById).getDrawable())) != null && !bitmapDrawable2Bitmap.isRecycled() && bitmapDrawable2Bitmap.getNativeInstance() != 0) {
                LogUtils.d("MessageUtils", "getButtonImage bitmap width : " + bitmapDrawable2Bitmap.getWidth() + " height : " + bitmapDrawable2Bitmap.getHeight());
                return getBitmapByte(bitmapDrawable2Bitmap);
            }
        } catch (Exception e) {
            LogUtils.e("MessageUtils", "getButtonImage exception viewId: " + i + " exception=" + e.getMessage());
        }
        return null;
    }

    public static synchronized byte[] getImageViewImage(ViewState viewState, int i) {
        Bitmap bitmapDrawable2Bitmap;
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if ((viewFindViewById instanceof ImageView) && (bitmapDrawable2Bitmap = drawable2Bitmap(((ImageView) viewFindViewById).getDrawable())) != null && !bitmapDrawable2Bitmap.isRecycled() && bitmapDrawable2Bitmap.getNativeInstance() != 0) {
                LogUtils.d("MessageUtils", "getImageViewImage bitmap width : " + bitmapDrawable2Bitmap.getWidth() + " height : " + bitmapDrawable2Bitmap.getHeight());
                return getBitmapByte(bitmapDrawable2Bitmap);
            }
        } catch (Exception e) {
            LogUtils.e("MessageUtils", "getImageViewImage exception viewId: " + i + " exception=" + e.getMessage());
        }
        return null;
    }

    public static int getTextViewColor(ViewState viewState, int i) {
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if (viewFindViewById instanceof TextView) {
                return ((TextView) viewFindViewById).getCurrentTextColor();
            }
            return -1;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getTextViewColor exception viewId: ", " exception="), "MessageUtils");
            return -1;
        }
    }

    public static String getTextViewText(ViewState viewState, int i) {
        try {
            View viewFindViewById = viewState.view.findViewById(getViewId(i));
            if (viewFindViewById instanceof TextView) {
                return ((TextView) viewFindViewById).getText().toString();
            }
            return null;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getTextViewText exception viewId: ", " exception="), "MessageUtils");
            return null;
        }
    }

    public static int getViewId(int i) {
        switch (i) {
            case 0:
                return R.id.btn_left;
            case 1:
                return R.id.btn_center;
            case 2:
                return R.id.btn_right;
            case 3:
                return R.id.iv_small;
            case 4:
                return R.id.iv_large;
            case 5:
                return R.id.tv_title;
            case 6:
                return R.id.tv_content;
            case 7:
                return R.id.view_background;
            default:
                return -1;
        }
    }

    public static String shortMessageLog(MessageStub messageStub) {
        return "id: " + messageStub.getMessage().getMessageId() + " package: " + messageStub.getMessage().getPackageName() + " status: " + messageStub.getMessage().getStatus();
    }
}

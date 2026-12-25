package com.oplus.systemui.keyguard.clock;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.widget.TextView;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImageClockHelper {
    public static final Companion Companion = new Companion();
    private static volatile ImageClockHelper instance;
    private final Context mContext;
    public float mNumHeight;
    private final int[] mNumIds;
    public final float mNumVerticalPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ImageClockHelper getInstance(Context context) {
            ImageClockHelper imageClockHelper;
            ImageClockHelper imageClockHelper2 = ImageClockHelper.instance;
            if (imageClockHelper2 != null) {
                return imageClockHelper2;
            }
            synchronized (ImageClockHelper.class) {
                imageClockHelper = ImageClockHelper.instance;
                if (imageClockHelper == null) {
                    imageClockHelper = new ImageClockHelper(context);
                    ImageClockHelper.instance = imageClockHelper;
                }
            }
            return imageClockHelper;
        }
    }

    public ImageClockHelper(Context context) {
        this.mContext = context;
        Resources resources = context.getResources();
        this.mNumHeight = resources.getDimension(R.dimen.clock_time_text_height);
        this.mNumVerticalPadding = resources.getDimension(R.dimen.clock_time_img_vertical_padding);
        this.mNumIds = new int[]{R.drawable.keyguard_clock_num_0, R.drawable.keyguard_clock_num_1, R.drawable.keyguard_clock_num_2, R.drawable.keyguard_clock_num_3, R.drawable.keyguard_clock_num_4, R.drawable.keyguard_clock_num_5, R.drawable.keyguard_clock_num_6, R.drawable.keyguard_clock_num_7, R.drawable.keyguard_clock_num_8, R.drawable.keyguard_clock_num_9};
    }

    public final BitmapDrawable getDrawableByChar(char c, float f) {
        if (Intrinsics.compare((int) c, 48) < 0 || Intrinsics.compare((int) c, 57) > 0) {
            return null;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.mContext.getResources().getDrawable(this.mNumIds[c - '0']);
        float f2 = this.mNumHeight - this.mNumVerticalPadding;
        float width = bitmapDrawable.getBitmap().getWidth() / (bitmapDrawable.getBitmap().getHeight() / f2);
        if (f > 0.0f) {
            f2 *= f;
            width *= f;
        }
        bitmapDrawable.setBounds(0, 0, (int) width, (int) f2);
        return bitmapDrawable;
    }

    public final void setNumHeight(float f) {
        this.mNumHeight = f;
    }

    public final void setTextImg(TextView textView, String str) {
        BitmapDrawable drawableByChar = str.length() > 0 ? getDrawableByChar(str.charAt(0), 0.0f) : null;
        BitmapDrawable drawableByChar2 = str.length() > 1 ? getDrawableByChar(str.charAt(1), 0.0f) : null;
        textView.setText((CharSequence) null);
        textView.setCompoundDrawables(drawableByChar, null, drawableByChar2, null);
    }

    public final void setTextPoint(TextView textView) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.mContext.getResources().getDrawable(R.drawable.keyguard_clock_point);
        float f = this.mNumHeight - this.mNumVerticalPadding;
        bitmapDrawable.setBounds(0, 0, (int) (bitmapDrawable.getBitmap().getWidth() / (bitmapDrawable.getBitmap().getHeight() / f)), (int) f);
        textView.setText((CharSequence) null);
        textView.setBackground(bitmapDrawable);
    }

    public final void setTextImg(TextView textView, String str, float f) {
        BitmapDrawable drawableByChar = str.length() > 0 ? getDrawableByChar(str.charAt(0), f) : null;
        BitmapDrawable drawableByChar2 = str.length() > 1 ? getDrawableByChar(str.charAt(1), f) : null;
        textView.setText((CharSequence) null);
        textView.setCompoundDrawables(drawableByChar, null, drawableByChar2, null);
    }
}

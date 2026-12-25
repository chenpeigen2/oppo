package com.coui.appcompat.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextView;
import com.support.appcompat.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUITextView extends AppCompatTextView {
    public final Context mContext;
    public boolean mDebug;

    public COUITextView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mDebug = false;
        this.mContext = context;
        if ("debug".equals((String) getTag())) {
            setDebug(Boolean.TRUE);
        }
        Resources.Theme theme = context.getTheme();
        int[] iArr = R$styleable.COUITextView;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i, -1);
        float f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (f == 1.0f) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, iArr, i, -1);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(resourceId, R$styleable.COUITextAppearance);
                float f2 = typedArrayObtainStyledAttributes3.getFloat(0, 1.0f);
                if (f2 >= 1.0f) {
                    setLineSpacing(0.0f, f2);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        if (this.mDebug) {
            int fontMetricsInt = getPaint().getFontMetricsInt(null);
            Log.i("COUITextViewDebug", "textSize: " + getTextSize() + ", lineHeight: " + getLineHeight() + ", fontHeight: " + fontMetricsInt + ", Multiplier: " + getLineSpacingMultiplier());
        }
    }

    public void setDebug(Boolean bool) {
        this.mDebug = bool.booleanValue();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) throws Resources.NotFoundException {
        super.setTextAppearance(i);
        TypedArray typedArrayObtainStyledAttributes = this.mContext.getTheme().obtainStyledAttributes(i, R$styleable.COUITextAppearance);
        float f = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        if (f >= 1.0f) {
            setLineSpacing(0.0f, f);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUITextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public COUITextView(Context context) {
        this(context, null);
    }
}

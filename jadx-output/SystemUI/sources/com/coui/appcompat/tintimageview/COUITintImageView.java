package com.coui.appcompat.tintimageview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.TintTypedArray;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUITintImageView extends AppCompatImageView {
    public static final int[] TINT_ATTRS = {R.attr.background, R.attr.src};
    public final COUITintManager mTintManager;

    public COUITintImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(i, 0, getContext(), attributeSet, TINT_ATTRS);
        if (tintTypedArrayObtainStyledAttributes.mWrapped.length() > 0) {
            if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(0)) {
                setBackgroundDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(0));
            }
            if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(1)) {
                setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(1));
            }
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        WeakHashMap weakHashMap = COUITintManager.INSTANCE_CACHE;
        COUITintManager cOUITintManager = (COUITintManager) weakHashMap.get(context);
        if (cOUITintManager == null) {
            cOUITintManager = new COUITintManager();
            cOUITintManager.mContextRef = new WeakReference(context);
            VarHandle.storeStoreFence();
            weakHashMap.put(context, cOUITintManager);
        }
        this.mTintManager = cOUITintManager;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        COUITintManager cOUITintManager = this.mTintManager;
        Context context = (Context) cOUITintManager.mContextRef.get();
        Drawable drawable = null;
        ColorStateList colorStateList = null;
        if (context != null) {
            Drawable drawable2 = context.getDrawable(i);
            if (drawable2 != null) {
                drawable2 = drawable2.mutate();
                if (((Context) cOUITintManager.mContextRef.get()) != null) {
                    SparseArray sparseArray = cOUITintManager.mTintLists;
                    colorStateList = sparseArray != null ? (ColorStateList) sparseArray.get(i) : null;
                    if (colorStateList != null) {
                        if (cOUITintManager.mTintLists == null) {
                            cOUITintManager.mTintLists = new SparseArray();
                        }
                        cOUITintManager.mTintLists.append(i, colorStateList);
                    }
                }
                if (colorStateList != null) {
                    drawable2.setTintList(colorStateList);
                }
            }
            drawable = drawable2;
        }
        setImageDrawable(drawable);
    }

    public COUITintImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITintImageView(Context context) {
        this(context, null);
    }
}

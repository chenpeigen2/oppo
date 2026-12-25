package com.oplus.posteffect;

import android.graphics.Rect;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.manager.BlurStateListener;
import com.oplus.posteffect.util.Log;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BlurBitmapFactory$blurStateListener$1 implements BlurStateListener {
    public /* synthetic */ BlurBitmapFactory this$0;

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public void onBlurComplete(int i, ContentImage contentImage, int i2, float f, Rect rect) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Log.DEBUG) {
            Log.d("BlurBitmapFactory", "Factory#" + hashCode() + " update blur[drawableId#" + i + ']');
        }
        BlurBitmapFactory.access$updateBitmap(this.this$0, contentImage, i2, f, rect);
    }

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public final void onBlurReleased() {
    }

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public final void onBlurRemoved(int i) {
        Log.i("BlurBitmapFactory", "Factory#" + hashCode() + " remove blur[drawableId#" + i + ']');
        this.this$0.blurDrawableManager.removeBlurDrawable(hashCode());
    }
}

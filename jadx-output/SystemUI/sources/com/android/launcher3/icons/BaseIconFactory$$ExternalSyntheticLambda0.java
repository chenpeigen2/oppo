package com.android.launcher3.icons;

import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import com.android.launcher3.icons.BaseIconFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BaseIconFactory$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseIconFactory f$0;

    public /* synthetic */ BaseIconFactory$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IconShape iconShapeGenerateIconShape;
        int i = this.$r8$classId;
        BaseIconFactory baseIconFactory = this.f$0;
        switch (i) {
            case 0:
                return new ShadowGenerator(baseIconFactory.iconBitmapSize);
            default:
                BaseIconFactory.Companion companion = BaseIconFactory.Companion;
                int i2 = baseIconFactory.iconBitmapSize;
                companion.getClass();
                synchronized (BaseIconFactory.defaultIconShapeCache) {
                    WeakReference weakReference = (WeakReference) BaseIconFactory.defaultIconShapeCache.get(i2);
                    iconShapeGenerateIconShape = weakReference != null ? (IconShape) weakReference.get() : null;
                    if (iconShapeGenerateIconShape == null) {
                        AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(new ColorDrawable(-16777216), null);
                        adaptiveIconDrawable.setBounds(0, 0, i2, i2);
                        iconShapeGenerateIconShape = GraphicsUtils.generateIconShape(i2, adaptiveIconDrawable.getIconMask());
                        BaseIconFactory.defaultIconShapeCache.set(i2, new WeakReference(iconShapeGenerateIconShape));
                    }
                }
                return iconShapeGenerateIconShape;
        }
    }
}

package com.airbnb.lottie.compose;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Typeface;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieDynamicProperties {
    private final List<LottieDynamicProperty> bitmapProperties;
    private final List<LottieDynamicProperty> charSequenceProperties;
    private final List<LottieDynamicProperty> colorFilterProperties;
    private final List<LottieDynamicProperty> floatProperties;
    private final List<LottieDynamicProperty> intArrayProperties;
    private final List<LottieDynamicProperty> intProperties;
    private final List<LottieDynamicProperty> pathProperties;
    private final List<LottieDynamicProperty> pointFProperties;
    private final List<LottieDynamicProperty> scaleProperties;
    private final List<LottieDynamicProperty> typefaceProperties;

    public LottieDynamicProperties(List<? extends LottieDynamicProperty> list) {
        List<? extends LottieDynamicProperty> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((LottieDynamicProperty) obj).getProperty$external__lottie__android_common__lottie_compose() instanceof Integer) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((LottieDynamicProperty) obj2).getProperty$external__lottie__android_common__lottie_compose() instanceof PointF) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (((LottieDynamicProperty) obj3).getProperty$external__lottie__android_common__lottie_compose() instanceof Float) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            if (((LottieDynamicProperty) obj4).getProperty$external__lottie__android_common__lottie_compose() instanceof ScaleXY) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list2) {
            if (((LottieDynamicProperty) obj5).getProperty$external__lottie__android_common__lottie_compose() instanceof ColorFilter) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : list2) {
            if (((LottieDynamicProperty) obj6).getProperty$external__lottie__android_common__lottie_compose() instanceof Object[]) {
                arrayList6.add(obj6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list2) {
            if (((LottieDynamicProperty) obj7).getProperty$external__lottie__android_common__lottie_compose() instanceof Typeface) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : list2) {
            if (((LottieDynamicProperty) obj8).getProperty$external__lottie__android_common__lottie_compose() instanceof Bitmap) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj9 : list2) {
            if (((LottieDynamicProperty) obj9).getProperty$external__lottie__android_common__lottie_compose() instanceof CharSequence) {
                arrayList9.add(obj9);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj10 : list2) {
            if (((LottieDynamicProperty) obj10).getProperty$external__lottie__android_common__lottie_compose() instanceof Path) {
                arrayList10.add(obj10);
            }
        }
        this(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10);
    }

    public final void addTo$external__lottie__android_common__lottie_compose(LottieDrawable lottieDrawable) {
        for (LottieDynamicProperty lottieDynamicProperty : this.intProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose = lottieDynamicProperty.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose = lottieDynamicProperty.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose = lottieDynamicProperty.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose, property$external__lottie__android_common__lottie_compose, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty2 : this.pointFProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose2 = lottieDynamicProperty2.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose2 = lottieDynamicProperty2.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose2 = lottieDynamicProperty2.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose2, property$external__lottie__android_common__lottie_compose2, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose2.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty3 : this.floatProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose3 = lottieDynamicProperty3.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose3 = lottieDynamicProperty3.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose3 = lottieDynamicProperty3.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose3, property$external__lottie__android_common__lottie_compose3, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose3.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty4 : this.scaleProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose4 = lottieDynamicProperty4.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose4 = lottieDynamicProperty4.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose4 = lottieDynamicProperty4.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose4, property$external__lottie__android_common__lottie_compose4, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose4.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty5 : this.colorFilterProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose5 = lottieDynamicProperty5.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose5 = lottieDynamicProperty5.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose5 = lottieDynamicProperty5.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose5, property$external__lottie__android_common__lottie_compose5, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose5.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty6 : this.intArrayProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose6 = lottieDynamicProperty6.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose6 = lottieDynamicProperty6.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose6 = lottieDynamicProperty6.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose6, property$external__lottie__android_common__lottie_compose6, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose6.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty7 : this.typefaceProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose7 = lottieDynamicProperty7.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose7 = lottieDynamicProperty7.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose7 = lottieDynamicProperty7.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose7, property$external__lottie__android_common__lottie_compose7, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose7.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty8 : this.bitmapProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose8 = lottieDynamicProperty8.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose8 = lottieDynamicProperty8.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose8 = lottieDynamicProperty8.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose8, property$external__lottie__android_common__lottie_compose8, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose8.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty9 : this.charSequenceProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose9 = lottieDynamicProperty9.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose9 = lottieDynamicProperty9.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose9 = lottieDynamicProperty9.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose9, property$external__lottie__android_common__lottie_compose9, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose9.invoke(lottieFrameInfo);
                }
            });
        }
        for (LottieDynamicProperty lottieDynamicProperty10 : this.pathProperties) {
            KeyPath keyPath$external__lottie__android_common__lottie_compose10 = lottieDynamicProperty10.getKeyPath$external__lottie__android_common__lottie_compose();
            Object property$external__lottie__android_common__lottie_compose10 = lottieDynamicProperty10.getProperty$external__lottie__android_common__lottie_compose();
            final Function1 callback$external__lottie__android_common__lottie_compose10 = lottieDynamicProperty10.getCallback$external__lottie__android_common__lottie_compose();
            lottieDrawable.addValueCallback(keyPath$external__lottie__android_common__lottie_compose10, property$external__lottie__android_common__lottie_compose10, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return callback$external__lottie__android_common__lottie_compose10.invoke(lottieFrameInfo);
                }
            });
        }
    }

    public final void removeFrom$external__lottie__android_common__lottie_compose(LottieDrawable lottieDrawable) {
        for (LottieDynamicProperty lottieDynamicProperty : this.intProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty2 : this.pointFProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty2.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty2.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty3 : this.floatProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty3.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty3.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty4 : this.scaleProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty4.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty4.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty5 : this.colorFilterProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty5.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty5.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty6 : this.intArrayProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty6.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty6.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty7 : this.typefaceProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty7.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty7.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty8 : this.bitmapProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty8.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty8.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty9 : this.charSequenceProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty9.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty9.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
        for (LottieDynamicProperty lottieDynamicProperty10 : this.pathProperties) {
            lottieDrawable.addValueCallback(lottieDynamicProperty10.getKeyPath$external__lottie__android_common__lottie_compose(), lottieDynamicProperty10.getProperty$external__lottie__android_common__lottie_compose(), null);
        }
    }

    public LottieDynamicProperties(List<LottieDynamicProperty> list, List<LottieDynamicProperty> list2, List<LottieDynamicProperty> list3, List<LottieDynamicProperty> list4, List<LottieDynamicProperty> list5, List<LottieDynamicProperty> list6, List<LottieDynamicProperty> list7, List<LottieDynamicProperty> list8, List<LottieDynamicProperty> list9, List<LottieDynamicProperty> list10) {
        this.intProperties = list;
        this.pointFProperties = list2;
        this.floatProperties = list3;
        this.scaleProperties = list4;
        this.colorFilterProperties = list5;
        this.intArrayProperties = list6;
        this.typefaceProperties = list7;
        this.bitmapProperties = list8;
        this.charSequenceProperties = list9;
        this.pathProperties = list10;
    }
}

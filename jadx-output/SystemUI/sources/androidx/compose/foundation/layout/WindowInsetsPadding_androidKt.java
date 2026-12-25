package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInsetsPadding_androidKt {
    private static final Function1 captionBarLambda;
    private static final Function1 displayCutoutLambda;
    private static final Function1 imeLambda;
    private static final Function1 mandatorySystemGesturesLambda;
    private static final Function1 navigationBarsLambda;
    private static final Function1 safeContentLambda;
    private static final Function1 safeDrawingLambda;
    private static final Function1 safeGesturesLambda;
    private static final Function1 statusBarsLambda;
    private static final Function1 systemBarsLambda;
    private static final Function1 systemGesturesLambda;
    private static final Function1 waterfallLambda;

    static {
        final int i = 0;
        safeDrawingLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i2 = 5;
        safeGesturesLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i2) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i3 = 6;
        safeContentLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i3) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i4 = 7;
        systemBarsLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i4) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i5 = 8;
        displayCutoutLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i5) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i6 = 9;
        statusBarsLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i6) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i7 = 10;
        imeLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i7) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i8 = 11;
        navigationBarsLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i8) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i9 = 1;
        captionBarLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i9) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i10 = 2;
        waterfallLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i10) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i11 = 3;
        systemGesturesLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i11) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
        final int i12 = 4;
        mandatorySystemGesturesLambda = new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj;
                switch (i12) {
                    case 0:
                        return windowInsetsHolder.getSafeDrawing();
                    case 1:
                        return windowInsetsHolder.getCaptionBar();
                    case 2:
                        return windowInsetsHolder.getWaterfall();
                    case 3:
                        return windowInsetsHolder.getSystemGestures();
                    case 4:
                        return windowInsetsHolder.getMandatorySystemGestures();
                    case 5:
                        return windowInsetsHolder.getSafeGestures();
                    case 6:
                        return windowInsetsHolder.getSafeContent();
                    case 7:
                        return windowInsetsHolder.getSystemBars();
                    case 8:
                        return windowInsetsHolder.getDisplayCutout();
                    case 9:
                        return windowInsetsHolder.getStatusBars();
                    case 10:
                        return windowInsetsHolder.getIme();
                    default:
                        return windowInsetsHolder.getNavigationBars();
                }
            }
        };
    }

    public static final Modifier captionBarPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$captionBarPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("captionBarPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), captionBarLambda);
    }

    public static final Modifier displayCutoutPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$displayCutoutPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("displayCutoutPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), displayCutoutLambda);
    }

    public static final Modifier imePadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("imePadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), imeLambda);
    }

    public static final Modifier mandatorySystemGesturesPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$mandatorySystemGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("mandatorySystemGesturesPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), mandatorySystemGesturesLambda);
    }

    public static final Modifier navigationBarsPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$navigationBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("navigationBarsPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), navigationBarsLambda);
    }

    public static final Modifier safeContentPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeContentPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("safeContentPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), safeContentLambda);
    }

    public static final Modifier safeDrawingPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeDrawingPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("safeDrawingPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), safeDrawingLambda);
    }

    public static final Modifier safeGesturesPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("safeGesturesPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), safeGesturesLambda);
    }

    public static final Modifier statusBarsPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$statusBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("statusBarsPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), statusBarsLambda);
    }

    public static final Modifier systemBarsPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("systemBarsPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), systemBarsLambda);
    }

    public static final Modifier systemGesturesPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("systemGesturesPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), systemGesturesLambda);
    }

    public static final Modifier waterfallPadding(Modifier modifier) {
        return windowInsetsPadding(modifier, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$waterfallPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((InspectorInfo) obj).setName("waterfallPadding");
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), waterfallLambda);
    }

    public static final Modifier windowInsetsPadding(Modifier modifier, Function1 function1, Function1 function12) {
        return modifier.then(new SystemInsetsPaddingModifierElement(function1, function12));
    }
}

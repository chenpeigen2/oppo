package com.android.systemui.plugins;

import android.util.Log;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimationsProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockControllerProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventsProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceControllerProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEventsProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayoutProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPluginProtector;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderProtector;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProtector;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProviderProtector;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElementProtector;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PluginProtector {
    private static final String TAG = "PluginProtector";
    private static final Map<Class, Factory> sFactories;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    interface Factory {
        Object create(Object obj, ProtectedPluginListener protectedPluginListener);
    }

    static {
        final int i = 0;
        final int i2 = 5;
        final int i3 = 6;
        final int i4 = 7;
        final int i5 = 8;
        final int i6 = 9;
        final int i7 = 10;
        final int i8 = 11;
        final int i9 = 1;
        final int i10 = 2;
        final int i11 = 3;
        final int i12 = 4;
        sFactories = Map.ofEntries(Map.entry(TestPlugin.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockAnimations.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i2) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockController.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i3) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockEvents.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i4) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockFaceController.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i5) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockFaceEvents.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i6) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockFaceLayout.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i7) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockProvider.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i8) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(ClockProviderPlugin.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i9) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(LockscreenElement.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i10) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(LockscreenElementProvider.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i11) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }), Map.entry(MovableLockscreenElement.class, new Factory() { // from class: com.android.systemui.plugins.PluginProtector$$ExternalSyntheticLambda0
            @Override // com.android.systemui.plugins.PluginProtector.Factory
            public final Object create(Object obj, ProtectedPluginListener protectedPluginListener) {
                switch (i12) {
                    case 0:
                        return PluginProtector.lambda$static$0(obj, protectedPluginListener);
                    case 1:
                        return PluginProtector.lambda$static$8(obj, protectedPluginListener);
                    case 2:
                        return PluginProtector.lambda$static$9(obj, protectedPluginListener);
                    case 3:
                        return PluginProtector.lambda$static$10(obj, protectedPluginListener);
                    case 4:
                        return PluginProtector.lambda$static$11(obj, protectedPluginListener);
                    case 5:
                        return PluginProtector.lambda$static$1(obj, protectedPluginListener);
                    case 6:
                        return PluginProtector.lambda$static$2(obj, protectedPluginListener);
                    case 7:
                        return PluginProtector.lambda$static$3(obj, protectedPluginListener);
                    case 8:
                        return PluginProtector.lambda$static$4(obj, protectedPluginListener);
                    case 9:
                        return PluginProtector.lambda$static$5(obj, protectedPluginListener);
                    case 10:
                        return PluginProtector.lambda$static$6(obj, protectedPluginListener);
                    default:
                        return PluginProtector.lambda$static$7(obj, protectedPluginListener);
                }
            }
        }));
    }

    private PluginProtector() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$0(Object obj, ProtectedPluginListener protectedPluginListener) {
        return TestPluginProtector.protect((TestPlugin) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$1(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockAnimationsProtector.protect((ClockAnimations) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$10(Object obj, ProtectedPluginListener protectedPluginListener) {
        return LockscreenElementProviderProtector.protect((LockscreenElementProvider) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$11(Object obj, ProtectedPluginListener protectedPluginListener) {
        return MovableLockscreenElementProtector.protect((MovableLockscreenElement) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$2(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockControllerProtector.protect((ClockController) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$3(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockEventsProtector.protect((ClockEvents) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$4(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockFaceControllerProtector.protect((ClockFaceController) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$5(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockFaceEventsProtector.protect((ClockFaceEvents) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$6(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockFaceLayoutProtector.protect((ClockFaceLayout) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$7(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockProviderProtector.protect((ClockProvider) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$8(Object obj, ProtectedPluginListener protectedPluginListener) {
        return ClockProviderPluginProtector.protect((ClockProviderPlugin) obj, protectedPluginListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$9(Object obj, ProtectedPluginListener protectedPluginListener) {
        return LockscreenElementProtector.protect((LockscreenElement) obj, protectedPluginListener);
    }

    public static <T> T protectIfAble(T t, ProtectedPluginListener protectedPluginListener) {
        T t2 = (T) tryProtect(t, protectedPluginListener);
        return t2 != null ? t2 : t;
    }

    public static <T> T tryProtect(T t, ProtectedPluginListener protectedPluginListener) {
        int i;
        HashSet hashSet = new HashSet();
        Class<?> superclass = t.getClass();
        while (true) {
            i = 0;
            if (superclass == null) {
                break;
            }
            Class<?>[] interfaces = superclass.getInterfaces();
            int length = interfaces.length;
            while (i < length) {
                hashSet.add(interfaces[i]);
                i++;
            }
            superclass = superclass.getSuperclass();
        }
        Iterator it = hashSet.iterator();
        Factory factory = null;
        while (it.hasNext()) {
            Factory factory2 = sFactories.get((Class) it.next());
            if (factory2 != null) {
                i++;
                factory = factory2;
            }
        }
        if (factory == null) {
            Log.i(TAG, "Wasn't able to wrap " + t);
            return null;
        }
        if (i < 2) {
            return (T) factory.create(t, protectedPluginListener);
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Plugin implements more than one protected interface");
        return null;
    }
}

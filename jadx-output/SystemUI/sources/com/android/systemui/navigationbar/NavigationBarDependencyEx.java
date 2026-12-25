package com.android.systemui.navigationbar;

import android.content.Context;
import com.android.systemui.navigationbar.buttons.KeyButtonViewEx;
import com.android.systemui.navigationbar.views.NavigationBar;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NavigationBarDependencyEx {
    private final Lazy keyButtonViewEx$delegate;
    private final Lazy narBarViewControlEx$delegate;
    private final Lazy navBarController$delegate;
    private final Lazy navBarGestureGearEx$delegate;
    private final Lazy navBarModeControllerEx$delegate;
    private final Lazy navigationBarGestureUpEx$delegate;
    private final Lazy navigationBarManager$delegate;
    private final Lazy utilsStaticToolsExImpl$delegate;

    public NavigationBarDependencyEx(Context context) {
        final int i = 0;
        NavigationBarDependencyEx$$ExternalSyntheticLambda0 navigationBarDependencyEx$$ExternalSyntheticLambda0 = new NavigationBarDependencyEx$$ExternalSyntheticLambda0(0);
        navigationBarDependencyEx$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.narBarViewControlEx$delegate = LazyKt__LazyJVMKt.lazy(navigationBarDependencyEx$$ExternalSyntheticLambda0);
        final int i2 = 1;
        NavigationBarDependencyEx$$ExternalSyntheticLambda0 navigationBarDependencyEx$$ExternalSyntheticLambda02 = new NavigationBarDependencyEx$$ExternalSyntheticLambda0(1);
        navigationBarDependencyEx$$ExternalSyntheticLambda02.f$0 = context;
        VarHandle.storeStoreFence();
        this.navBarModeControllerEx$delegate = LazyKt__LazyJVMKt.lazy(navigationBarDependencyEx$$ExternalSyntheticLambda02);
        final int i3 = 2;
        NavigationBarDependencyEx$$ExternalSyntheticLambda0 navigationBarDependencyEx$$ExternalSyntheticLambda03 = new NavigationBarDependencyEx$$ExternalSyntheticLambda0(2);
        navigationBarDependencyEx$$ExternalSyntheticLambda03.f$0 = context;
        VarHandle.storeStoreFence();
        this.navBarGestureGearEx$delegate = LazyKt__LazyJVMKt.lazy(navigationBarDependencyEx$$ExternalSyntheticLambda03);
        this.navBarController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.navigationbar.NavigationBarDependencyEx$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new NavBarControllerEx();
                    case 1:
                        return new UtilsStaticToolsEx();
                    case 2:
                        return new OplusNavigationBarManagerEx();
                    case 3:
                        return new KeyButtonViewEx();
                    default:
                        return new NavigationBarGestureUpEx();
                }
            }
        });
        this.utilsStaticToolsExImpl$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.navigationbar.NavigationBarDependencyEx$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new NavBarControllerEx();
                    case 1:
                        return new UtilsStaticToolsEx();
                    case 2:
                        return new OplusNavigationBarManagerEx();
                    case 3:
                        return new KeyButtonViewEx();
                    default:
                        return new NavigationBarGestureUpEx();
                }
            }
        });
        this.navigationBarManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.navigationbar.NavigationBarDependencyEx$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new NavBarControllerEx();
                    case 1:
                        return new UtilsStaticToolsEx();
                    case 2:
                        return new OplusNavigationBarManagerEx();
                    case 3:
                        return new KeyButtonViewEx();
                    default:
                        return new NavigationBarGestureUpEx();
                }
            }
        });
        final int i4 = 3;
        this.keyButtonViewEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.navigationbar.NavigationBarDependencyEx$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new NavBarControllerEx();
                    case 1:
                        return new UtilsStaticToolsEx();
                    case 2:
                        return new OplusNavigationBarManagerEx();
                    case 3:
                        return new KeyButtonViewEx();
                    default:
                        return new NavigationBarGestureUpEx();
                }
            }
        });
        final int i5 = 4;
        this.navigationBarGestureUpEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.navigationbar.NavigationBarDependencyEx$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return new NavBarControllerEx();
                    case 1:
                        return new UtilsStaticToolsEx();
                    case 2:
                        return new OplusNavigationBarManagerEx();
                    case 3:
                        return new KeyButtonViewEx();
                    default:
                        return new NavigationBarGestureUpEx();
                }
            }
        });
    }

    public KeyButtonViewEx getKeyButtonViewEx() {
        return (KeyButtonViewEx) this.keyButtonViewEx$delegate.getValue();
    }

    public NavigationBarViewControlEx getNarBarViewControlEx() {
        return (NavigationBarViewControlEx) this.narBarViewControlEx$delegate.getValue();
    }

    public NavBarControllerEx getNavBarController() {
        return (NavBarControllerEx) this.navBarController$delegate.getValue();
    }

    public NavigationBarGestureGearEx getNavBarGestureGearEx() {
        return (NavigationBarGestureGearEx) this.navBarGestureGearEx$delegate.getValue();
    }

    public NavigationModeControllerEx getNavBarModeControllerEx() {
        return (NavigationModeControllerEx) this.navBarModeControllerEx$delegate.getValue();
    }

    public NavigationBarGestureUpEx getNavigationBarGestureUpEx() {
        return (NavigationBarGestureUpEx) this.navigationBarGestureUpEx$delegate.getValue();
    }

    public OplusNavigationBarManagerEx getNavigationBarManager() {
        return (OplusNavigationBarManagerEx) this.navigationBarManager$delegate.getValue();
    }

    public NavigationBarEx getNavigationbarEx(NavigationBar navigationBar) {
        return new NavigationBarEx(null);
    }

    public UtilsStaticToolsEx getUtilsStaticToolsExImpl() {
        return (UtilsStaticToolsEx) this.utilsStaticToolsExImpl$delegate.getValue();
    }
}

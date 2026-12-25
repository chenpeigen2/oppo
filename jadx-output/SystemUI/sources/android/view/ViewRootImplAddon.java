package android.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewRootImplAddon {
    public static final ViewRootImplAddon INSTANCE = new ViewRootImplAddon();

    public static final IViewRootImplWrapper oplusWrapper(ViewRootImpl viewRootImpl) {
        return viewRootImpl.getWrapper();
    }
}

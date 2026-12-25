package com.android.systemui.statusbar.policy;

import android.content.Context;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.statusbar.policy.ExtensionController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.leak.LeakDetector;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ExtensionControllerImpl implements ExtensionController {
    public final Context mDefaultContext;
    public final LeakDetector mLeakDetector;
    public final PluginManager mPluginManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExtensionBuilder {
        public ExtensionImpl mExtension;

        public final ExtensionImpl build() {
            ExtensionImpl extensionImpl = this.mExtension;
            Collections.sort(extensionImpl.mProducers, Comparator.comparingInt(new ExtensionControllerImpl$ExtensionBuilder$$ExternalSyntheticLambda0()));
            ExtensionImpl.m6848$$Nest$mnotifyChanged(extensionImpl);
            return extensionImpl;
        }

        public final void withDefault(Supplier supplier) {
            ArrayList arrayList = this.mExtension.mProducers;
            ExtensionImpl.Default r0 = new ExtensionImpl.Default();
            r0.mSupplier = supplier;
            VarHandle.storeStoreFence();
            arrayList.add(r0);
        }

        public final void withPlugin(Class cls) {
            ExtensionImpl extensionImpl = this.mExtension;
            ArrayList arrayList = extensionImpl.mProducers;
            ExtensionImpl.PluginItem pluginItem = new ExtensionImpl.PluginItem();
            pluginItem.this$1 = extensionImpl;
            extensionImpl.this$0.mPluginManager.addPluginListener(pluginItem, cls, false);
            VarHandle.storeStoreFence();
            arrayList.add(pluginItem);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExtensionImpl implements ExtensionController.Extension {
        public ArrayList mCallbacks;
        public Object mItem;
        public Context mPluginContext;
        public ArrayList mProducers;
        public /* synthetic */ ExtensionControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Default implements Item {
            public Supplier mSupplier;

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Producer
            public final void destroy() {
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item, com.android.systemui.statusbar.policy.ExtensionControllerImpl.Producer
            public Object get() {
                return this.mSupplier.get();
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final int sortOrder() {
                return 4;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PluginItem implements Item, PluginListener {
            public Plugin mItem;
            public /* synthetic */ ExtensionImpl this$1;

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Producer
            public final void destroy() {
                this.this$1.this$0.mPluginManager.removePluginListener(this);
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item, com.android.systemui.statusbar.policy.ExtensionControllerImpl.Producer
            public Object get() {
                return this.mItem;
            }

            @Override // com.android.systemui.plugins.PluginListener
            public final void onPluginConnected(Plugin plugin, Context context) {
                ExtensionImpl extensionImpl = this.this$1;
                extensionImpl.mPluginContext = context;
                this.mItem = plugin;
                ExtensionImpl.m6848$$Nest$mnotifyChanged(extensionImpl);
            }

            @Override // com.android.systemui.plugins.PluginListener
            public final void onPluginDisconnected(Plugin plugin) {
                ExtensionImpl extensionImpl = this.this$1;
                extensionImpl.mPluginContext = null;
                this.mItem = null;
                ExtensionImpl.m6848$$Nest$mnotifyChanged(extensionImpl);
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final int sortOrder() {
                return 0;
            }
        }

        /* renamed from: -$$Nest$mnotifyChanged, reason: not valid java name */
        public static void m6848$$Nest$mnotifyChanged(ExtensionImpl extensionImpl) {
            if (extensionImpl.mItem != null) {
                extensionImpl.this$0.mLeakDetector.getClass();
            }
            extensionImpl.mItem = null;
            int i = 0;
            while (true) {
                if (i >= extensionImpl.mProducers.size()) {
                    break;
                }
                Object obj = ((Item) extensionImpl.mProducers.get(i)).get();
                if (obj != null) {
                    extensionImpl.mItem = obj;
                    break;
                }
                i++;
            }
            for (int i2 = 0; i2 < extensionImpl.mCallbacks.size(); i2++) {
                ((Consumer) extensionImpl.mCallbacks.get(i2)).accept(extensionImpl.mItem);
            }
        }

        @Override // com.android.systemui.statusbar.policy.ExtensionController.Extension
        public Object get() {
            return this.mItem;
        }

        @Override // com.android.systemui.statusbar.policy.ExtensionController.Extension
        public Context getContext() {
            Context context = this.mPluginContext;
            return context != null ? context : this.this$0.mDefaultContext;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Item extends Producer {
        @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Producer
        /* synthetic */ Object get();

        int sortOrder();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Producer {
        void destroy();

        Object get();
    }

    public ExtensionControllerImpl(Context context, LeakDetector leakDetector, PluginManager pluginManager, TunerService tunerService, ConfigurationController configurationController) {
        this.mDefaultContext = context;
        this.mLeakDetector = leakDetector;
        this.mPluginManager = pluginManager;
    }

    public final ExtensionBuilder newExtension() {
        ExtensionBuilder extensionBuilder = new ExtensionBuilder();
        ExtensionImpl extensionImpl = new ExtensionImpl();
        extensionImpl.this$0 = this;
        extensionImpl.mProducers = new ArrayList();
        extensionImpl.mCallbacks = new ArrayList();
        VarHandle.storeStoreFence();
        extensionBuilder.mExtension = extensionImpl;
        VarHandle.storeStoreFence();
        return extensionBuilder;
    }
}

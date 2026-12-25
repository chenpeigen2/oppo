package com.android.systemui.statusbar.notification.collection.init;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManager;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManagerFactory;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotifPipelineInitializer implements Dumpable, PipelineDumpable {
    public final DumpManager mDumpManager;
    public final GroupCoalescer mGroupCoalescer;
    public final ShadeListBuilder mListBuilder;
    public final NotifCollection mNotifCollection;
    public final NotifInflaterImpl mNotifInflater;
    public final NotifCoordinators mNotifPluggableCoordinators;
    public NotificationListener mNotificationService;
    public final NotifPipeline mPipelineWrapper;
    public final RenderStageManager mRenderStageManager;
    public ShadeViewManager mShadeViewManager;
    public final ShadeViewManagerFactory mShadeViewManagerFactory;

    public NotifPipelineInitializer(NotifPipeline notifPipeline, GroupCoalescer groupCoalescer, NotifCollection notifCollection, ShadeListBuilder shadeListBuilder, RenderStageManager renderStageManager, NotifCoordinators notifCoordinators, NotifInflaterImpl notifInflaterImpl, DumpManager dumpManager, ShadeViewManagerFactory shadeViewManagerFactory) {
        this.mPipelineWrapper = notifPipeline;
        this.mGroupCoalescer = groupCoalescer;
        this.mNotifCollection = notifCollection;
        this.mListBuilder = shadeListBuilder;
        this.mRenderStageManager = renderStageManager;
        this.mNotifPluggableCoordinators = notifCoordinators;
        this.mDumpManager = dumpManager;
        this.mNotifInflater = notifInflaterImpl;
        this.mShadeViewManagerFactory = shadeViewManagerFactory;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        dumpPipeline(new PipelineDumper(printWriter));
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.println("STAGE 0: SETUP");
        pipelineDumper.dump("notifPluggableCoordinators", this.mNotifPluggableCoordinators);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 1: LISTEN");
        pipelineDumper.dump("notificationService", this.mNotificationService);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 2: BATCH EVENTS");
        pipelineDumper.dump("groupCoalescer", this.mGroupCoalescer);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 3: COLLECT");
        pipelineDumper.dump("notifCollection", this.mNotifCollection);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 4: BUILD LIST");
        pipelineDumper.dump("listBuilder", this.mListBuilder);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 5: DISPATCH RENDER");
        pipelineDumper.dump("renderStageManager", this.mRenderStageManager);
        pipelineDumper.println("");
        pipelineDumper.println("STAGE 6: UPDATE SHADE");
        pipelineDumper.dump("shadeViewManager", this.mShadeViewManager);
    }
}

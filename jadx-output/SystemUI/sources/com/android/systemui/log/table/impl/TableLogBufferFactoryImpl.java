package com.android.systemui.log.table.impl;

import android.app.ActivityManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBufferHelper;
import com.android.systemui.log.LogProxy;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.util.time.SystemClock;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TableLogBufferFactoryImpl implements TableLogBufferFactory {
    private final DumpManager dumpManager;
    private final ConcurrentHashMap<String, TableLogBuffer> existingBuffers = new ConcurrentHashMap<>();
    private final LogProxy logProxy;
    private final LogcatEchoTracker logcatEchoTracker;
    private final SystemClock systemClock;

    public TableLogBufferFactoryImpl(DumpManager dumpManager, SystemClock systemClock, LogcatEchoTracker logcatEchoTracker, LogProxy logProxy) {
        this.dumpManager = dumpManager;
        this.systemClock = systemClock;
        this.logcatEchoTracker = logcatEchoTracker;
        this.logProxy = logProxy;
    }

    @Override // com.android.systemui.log.table.TableLogBufferFactory
    public TableLogBuffer create(String str, int i) {
        LogBufferHelper.Companion.getClass();
        if (ActivityManager.isLowRamDeviceStatic() || FeatureOption.isOplusConfigGo()) {
            i = Math.min(i, 20);
        }
        TableLogBufferImpl tableLogBufferImpl = new TableLogBufferImpl(i, str, this.systemClock, this.logcatEchoTracker, this.logProxy);
        this.dumpManager.registerTableLogBuffer(str, tableLogBufferImpl);
        return tableLogBufferImpl;
    }

    @Override // com.android.systemui.log.table.TableLogBufferFactory
    public TableLogBuffer getOrCreate(String str, int i) {
        TableLogBuffer tableLogBuffer;
        synchronized (this.existingBuffers) {
            try {
                TableLogBuffer tableLogBufferCreate = this.existingBuffers.get(str);
                if (tableLogBufferCreate == null) {
                    tableLogBufferCreate = create(str, i);
                    this.existingBuffers.put(str, tableLogBufferCreate);
                }
                tableLogBuffer = tableLogBufferCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tableLogBuffer;
    }
}

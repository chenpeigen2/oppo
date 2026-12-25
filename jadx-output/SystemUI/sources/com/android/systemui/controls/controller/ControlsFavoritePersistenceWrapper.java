package com.android.systemui.controls.controller;

import android.app.backup.BackupManager;
import android.content.ComponentName;
import android.util.AtomicFile;
import android.util.Log;
import android.util.Xml;
import com.android.systemui.backup.BackupHelper;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import libcore.io.IoUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsFavoritePersistenceWrapper {
    public static final Companion Companion = new Companion();
    public static final String FILE_NAME = "controls_favorites.xml";
    private static final String TAG = "ControlsFavoritePersistenceWrapper";
    private static final String TAG_COMPONENT = "component";
    private static final String TAG_CONTROL = "control";
    private static final String TAG_CONTROLS = "controls";
    private static final String TAG_ID = "id";
    private static final String TAG_STRUCTURE = "structure";
    private static final String TAG_STRUCTURES = "structures";
    private static final String TAG_SUBTITLE = "subtitle";
    private static final String TAG_TITLE = "title";
    private static final String TAG_TYPE = "type";
    private static final String TAG_VERSION = "version";
    private BackupManager backupManager;
    private final Executor executor;
    private File file;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsFavoritePersistenceWrapper$storeFavorites$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ List $structures;
        public /* synthetic */ ControlsFavoritePersistenceWrapper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            BackupManager backupManager;
            Log.d(ControlsFavoritePersistenceWrapper.TAG, "Saving data to file: " + this.this$0.file);
            AtomicFile atomicFile = new AtomicFile(this.this$0.file);
            Object controlsDataLock = BackupHelper.Companion.getControlsDataLock();
            List<StructureInfo> list = this.$structures;
            synchronized (controlsDataLock) {
                try {
                    FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                    try {
                        try {
                            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                            xmlSerializerNewSerializer.setOutput(fileOutputStreamStartWrite, "utf-8");
                            z = true;
                            xmlSerializerNewSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
                            xmlSerializerNewSerializer.startDocument(null, Boolean.TRUE);
                            xmlSerializerNewSerializer.startTag(null, ControlsFavoritePersistenceWrapper.TAG_VERSION);
                            xmlSerializerNewSerializer.text("1");
                            xmlSerializerNewSerializer.endTag(null, ControlsFavoritePersistenceWrapper.TAG_VERSION);
                            xmlSerializerNewSerializer.startTag(null, ControlsFavoritePersistenceWrapper.TAG_STRUCTURES);
                            for (StructureInfo structureInfo : list) {
                                xmlSerializerNewSerializer.startTag(null, ControlsFavoritePersistenceWrapper.TAG_STRUCTURE);
                                xmlSerializerNewSerializer.attribute(null, ControlsFavoritePersistenceWrapper.TAG_COMPONENT, structureInfo.getComponentName().flattenToString());
                                xmlSerializerNewSerializer.attribute(null, ControlsFavoritePersistenceWrapper.TAG_STRUCTURE, structureInfo.getStructure().toString());
                                xmlSerializerNewSerializer.startTag(null, "controls");
                                for (ControlInfo controlInfo : structureInfo.getControls()) {
                                    xmlSerializerNewSerializer.startTag(null, ControlsFavoritePersistenceWrapper.TAG_CONTROL);
                                    xmlSerializerNewSerializer.attribute(null, "id", controlInfo.getControlId());
                                    xmlSerializerNewSerializer.attribute(null, "title", controlInfo.getControlTitle().toString());
                                    xmlSerializerNewSerializer.attribute(null, ControlsFavoritePersistenceWrapper.TAG_SUBTITLE, controlInfo.getControlSubtitle().toString());
                                    xmlSerializerNewSerializer.attribute(null, "type", String.valueOf(controlInfo.getDeviceType()));
                                    xmlSerializerNewSerializer.endTag(null, ControlsFavoritePersistenceWrapper.TAG_CONTROL);
                                }
                                xmlSerializerNewSerializer.endTag(null, "controls");
                                xmlSerializerNewSerializer.endTag(null, ControlsFavoritePersistenceWrapper.TAG_STRUCTURE);
                            }
                            xmlSerializerNewSerializer.endTag(null, ControlsFavoritePersistenceWrapper.TAG_STRUCTURES);
                            xmlSerializerNewSerializer.endDocument();
                            atomicFile.finishWrite(fileOutputStreamStartWrite);
                        } finally {
                            IoUtils.closeQuietly(fileOutputStreamStartWrite);
                        }
                    } catch (Throwable unused) {
                        Log.e(ControlsFavoritePersistenceWrapper.TAG, "Failed to write file, reverting to previous version");
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        z = false;
                    }
                } catch (IOException e) {
                    Log.e(ControlsFavoritePersistenceWrapper.TAG, "Failed to start write file", e);
                    return;
                }
            }
            if (!z || (backupManager = this.this$0.backupManager) == null) {
                return;
            }
            backupManager.dataChanged();
        }
    }

    public ControlsFavoritePersistenceWrapper(File file, Executor executor, BackupManager backupManager) {
        this.file = file;
        this.executor = executor;
        this.backupManager = backupManager;
    }

    public static List parseXml(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ComponentName componentNameUnflattenFromString = null;
        String attributeValue = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return arrayList;
            }
            String name = xmlPullParser.getName();
            if (name == null) {
                name = "";
            }
            if (next == 2 && name.equals(TAG_STRUCTURE)) {
                componentNameUnflattenFromString = ComponentName.unflattenFromString(xmlPullParser.getAttributeValue(null, TAG_COMPONENT));
                attributeValue = xmlPullParser.getAttributeValue(null, TAG_STRUCTURE);
                if (attributeValue == null) {
                    attributeValue = "";
                }
            } else if (next == 2 && name.equals(TAG_CONTROL)) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "id");
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "title");
                String attributeValue4 = xmlPullParser.getAttributeValue(null, TAG_SUBTITLE);
                String str = attributeValue4 != null ? attributeValue4 : "";
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "type");
                Integer numValueOf = attributeValue5 != null ? Integer.valueOf(Integer.parseInt(attributeValue5)) : null;
                if (attributeValue2 != null && attributeValue3 != null && numValueOf != null) {
                    arrayList2.add(new ControlInfo(attributeValue2, attributeValue3, str, numValueOf.intValue()));
                }
            } else if (next == 3 && name.equals(TAG_STRUCTURE)) {
                componentNameUnflattenFromString.getClass();
                attributeValue.getClass();
                arrayList.add(new StructureInfo(componentNameUnflattenFromString, attributeValue, CollectionsKt___CollectionsKt.toList(arrayList2)));
                arrayList2.clear();
            }
        }
    }

    public final void changeFileAndBackupManager(File file, BackupManager backupManager) {
        this.file = file;
        this.backupManager = backupManager;
    }

    public final void deleteFile() {
        this.file.delete();
    }

    public final boolean getFileExists() {
        return this.file.exists();
    }

    public final List<StructureInfo> readFavorites() {
        List<StructureInfo> xml;
        if (!this.file.exists()) {
            Log.d(TAG, "No favorites, returning empty list");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.file));
            try {
                try {
                    try {
                        Log.d(TAG, "Reading data from file: " + this.file);
                        synchronized (BackupHelper.Companion.getControlsDataLock()) {
                            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                            xmlPullParserNewPullParser.setInput(bufferedInputStream, null);
                            xml = parseXml(xmlPullParserNewPullParser);
                        }
                        return xml;
                    } catch (IOException e) {
                        throw new IllegalStateException("Failed parsing favorites file: " + this.file, e);
                    }
                } catch (XmlPullParserException e2) {
                    throw new IllegalStateException("Failed parsing favorites file: " + this.file, e2);
                }
            } finally {
                IoUtils.closeQuietly(bufferedInputStream);
            }
        } catch (FileNotFoundException unused) {
            Log.i(TAG, "No file found");
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public final void storeFavorites(List<StructureInfo> list) {
        if (!list.isEmpty() || this.file.exists()) {
            Executor executor = this.executor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$structures = list;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }
    }
}

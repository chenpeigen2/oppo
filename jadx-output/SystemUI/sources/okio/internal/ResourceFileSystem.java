package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.JvmSystemFileSystem$$ExternalSyntheticOutline1;
import okio.Okio;
import okio.Path;
import okio.Sink;
import okio.Source;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ResourceFileSystem extends FileSystem {
    private static final Companion Companion = new Companion();
    private static final Path ROOT = Path.Companion.get("/", false);
    private final ClassLoader classLoader;
    private final Lazy roots$delegate;
    private final FileSystem systemFileSystem;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final boolean access$keepPath(Companion companion, Path path) {
            companion.getClass();
            return !StringsKt__StringsJVMKt.endsWith(path.name(), ".class", true);
        }

        public final Path getROOT() {
            return ResourceFileSystem.ROOT;
        }

        public final Path removeBase(Path path, Path path2) {
            return getROOT().resolve(StringsKt__StringsJVMKt.replace(StringsKt__StringsKt.removePrefix(path.toString(), (CharSequence) path2.toString()), '\\', '/', false));
        }
    }

    public static List $r8$lambda$facOLvgH430tWEbMJ6M5fXJ61zo(ResourceFileSystem resourceFileSystem) {
        int iLastIndexOf$default;
        ClassLoader classLoader = resourceFileSystem.classLoader;
        ArrayList list = Collections.list(classLoader.getResources(""));
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = list.get(i);
            i++;
            URL url = (URL) obj;
            url.getClass();
            Pair pair = Intrinsics.areEqual(url.getProtocol(), "file") ? TuplesKt.to(resourceFileSystem.systemFileSystem, Path.Companion.get(new File(url.toURI()), false)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList list2 = Collections.list(classLoader.getResources("META-INF/MANIFEST.MF"));
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = list2.get(i2);
            i2++;
            URL url2 = (URL) obj2;
            url2.getClass();
            String string = url2.toString();
            Pair pair2 = (StringsKt__StringsJVMKt.startsWith(string, "jar:file:", false) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(string, "!", 0, 6)) != -1) ? TuplesKt.to(ZipFilesKt.openZip(Path.Companion.get(new File(URI.create(string.substring(4, iLastIndexOf$default))), false), resourceFileSystem.systemFileSystem, new ResourceFileSystem$$ExternalSyntheticLambda1()), ROOT) : null;
            if (pair2 != null) {
                arrayList2.add(pair2);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
    }

    public ResourceFileSystem(ClassLoader classLoader, boolean z, FileSystem fileSystem) {
        this.classLoader = classLoader;
        this.systemFileSystem = fileSystem;
        ResourceFileSystem$$ExternalSyntheticLambda0 resourceFileSystem$$ExternalSyntheticLambda0 = new ResourceFileSystem$$ExternalSyntheticLambda0();
        resourceFileSystem$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.roots$delegate = LazyKt__LazyJVMKt.lazy(resourceFileSystem$$ExternalSyntheticLambda0);
        if (z) {
            getRoots().size();
        }
    }

    private final List<Pair<FileSystem, Path>> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        return ROOT.resolve(path, true);
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws FileNotFoundException {
        Path path2 = ROOT;
        String string = path2.resolve(path, true).relativeTo(path2).toString();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair<FileSystem, Path> pair : getRoots()) {
            FileSystem fileSystem = (FileSystem) pair.component1();
            Path path3 = (Path) pair.component2();
            try {
                List<Path> list = fileSystem.list(path3.resolve(string));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Companion.access$keepPath(Companion, (Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(Companion.removeBase((Path) obj2, path3));
                }
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt___CollectionsKt.toList(linkedHashSet);
        }
        throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("file not found: ", path));
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        Path path2 = ROOT;
        String string = path2.resolve(path, true).relativeTo(path2).toString();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<FileSystem, Path>> it = getRoots().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<FileSystem, Path> next = it.next();
            FileSystem fileSystem = (FileSystem) next.component1();
            Path path3 = (Path) next.component2();
            List<Path> listListOrNull = fileSystem.listOrNull(path3.resolve(string));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (Companion.access$keepPath(Companion, (Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(Companion.removeBase((Path) obj2, path3));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return CollectionsKt___CollectionsKt.toList(linkedHashSet);
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        if (!Companion.access$keepPath(Companion, path)) {
            return null;
        }
        Path path2 = ROOT;
        String string = path2.resolve(path, true).relativeTo(path2).toString();
        for (Pair<FileSystem, Path> pair : getRoots()) {
            FileMetadata fileMetadataMetadataOrNull = ((FileSystem) pair.component1()).metadataOrNull(((Path) pair.component2()).resolve(string));
            if (fileMetadataMetadataOrNull != null) {
                return fileMetadataMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) throws FileNotFoundException {
        if (!Companion.access$keepPath(Companion, path)) {
            throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("file not found: ", path));
        }
        Path path2 = ROOT;
        String string = path2.resolve(path, true).relativeTo(path2).toString();
        Iterator<Pair<FileSystem, Path>> it = getRoots().iterator();
        while (it.hasNext()) {
            Pair<FileSystem, Path> next = it.next();
            try {
                return ((FileSystem) next.component1()).openReadOnly(((Path) next.component2()).resolve(string));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("file not found: ", path));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        throw new IOException("resources are not writable");
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Source source(Path path) throws IOException {
        if (!Companion.access$keepPath(Companion, path)) {
            throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("file not found: ", path));
        }
        Path path2 = ROOT;
        URL resource = this.classLoader.getResource(path2.resolve(path, false).relativeTo(path2).toString());
        if (resource == null) {
            throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("file not found: ", path));
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        return Okio.source(uRLConnectionOpenConnection.getInputStream());
    }

    public /* synthetic */ ResourceFileSystem(ClassLoader classLoader, boolean z) {
        this(classLoader, z, FileSystem.SYSTEM);
    }
}

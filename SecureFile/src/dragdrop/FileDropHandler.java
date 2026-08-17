package dragdrop;

import java.awt.datatransfer.DataFlavor;
import java.io.File;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.TransferHandler;

public class FileDropHandler extends TransferHandler {

    private final JLabel fileLabel;
    private File selectedFile;

    public FileDropHandler(JLabel fileLabel) {
        this.fileLabel = fileLabel;
    }

    @Override
    public boolean canImport(TransferSupport support) {
        return support.isDataFlavorSupported(
                DataFlavor.javaFileListFlavor
        );
    }

    @Override
    public boolean importData(
            TransferSupport support
    ) {

        if (!canImport(support)) {
            return false;
        }

        try {

            List<File> files =
                    (List<File>) support
                            .getTransferable()
                            .getTransferData(
                                    DataFlavor.javaFileListFlavor
                            );

            selectedFile = files.get(0);

            fileLabel.setText(
                    selectedFile.getName()
            );

            return true;

        } catch (Exception ex) {

            ex.printStackTrace();
            return false;
        }
    }

    public File getSelectedFile() {
        return selectedFile;
    }
}
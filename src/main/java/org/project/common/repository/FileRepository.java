package org.project.common.repository;

import org.project.common.Identifiable;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

public class FileRepository<T extends Identifiable<ID>, ID> extends InMemoryRepository<T,ID>{
    //T -> can be product
    //ID ->
    private final Path path;
    private final CsvMapper<T> mapper;

    public FileRepository(Path path, CsvMapper<T> mapper) {
        // store both, then load()
        this.path = path;
        this.mapper = mapper;
        read();
    }

    @Override
    public void add(T item) {
        // super.save(item), then persist(), return item
        super.add(item);
        write();
    }

    @Override
    public boolean remove(ID id) {
        // super.deleteById(id); if true → persist()
        if(super.remove(id)){
            write();
            return true;
        }else return false;
    }

    private void read() {
        // file missing → return (first run)
        if (Files.notExists(path)) {
            return;
        }
        // read lines, skip the header line and blank lines
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = bufferedReader.readLine())  != null){
                if(line.isBlank()){
                    continue;
                }
                if(line.trim().equalsIgnoreCase(mapper.header())){
                    continue;
                }
                System.out.println(line);
                T item = mapper.fromLine(line);

                super.add(item);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // each line → mapper.fromLine → super.save(...)   (super, so it doesn't persist on every line)
    }

    private void write() {

        // createDirectories(parent)
        try {
            Files.createDirectories(path.getParent());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // write mapper.header(), then mapper.toLine(item) for every item in findAll()
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path.toFile()))){
            bufferedWriter.write(mapper.header());
            for (T item : super.getAll()){
                bufferedWriter.newLine();
                bufferedWriter.write(mapper.toLine(item));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

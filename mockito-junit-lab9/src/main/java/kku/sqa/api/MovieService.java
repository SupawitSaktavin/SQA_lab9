//นายศุภวิชญ์ ศักดิ์เทวินทร์ 663380239-8 Sec.1
package kku.sqa.api;

import java.util.List;

public interface MovieService {
	
	public List<String> getMovieCatalogue(String name, String typeMovie);
	
}

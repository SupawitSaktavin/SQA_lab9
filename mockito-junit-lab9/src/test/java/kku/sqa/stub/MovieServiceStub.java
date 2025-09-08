//นายศุภวิชญ์ ศักดิ์เทวินทร์ 663380239-8 Sec.1
package kku.sqa.stub;

import java.util.Arrays;
import java.util.List;

import kku.sqa.api.MovieService;

public class MovieServiceStub implements MovieService {
	
	public List<String> getMovieCatalogue(String name, String typeMovie) {
		return Arrays.asList(	"Top Gun: Maverick [action]", 
								"John Wick [action]",
								"Mission: Impossible [action]"
							);
	}

}

package list_extensions;

import gnu.getopt.Getopt;

import java.io.File;
import java.util.Set;

import org.apache.log4j.Logger;

import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Sets;
import com.google.common.io.Files;

/**
 * @author mark
 * 
 */
public class App
{
	/**
	 * Class logger
	 */
	private static Logger	log	= Logger.getLogger(App.class);

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(final String[] args) throws Exception
	{
		final Getopt g = new Getopt("list_extensions", args, "hm:nr:sS:u?");
		int c;
		final String arg;

		while ((c = g.getopt()) != -1)
		{
			switch (c)
			{
				case '?':
					App.printUsage();
					System.exit(0);
			}
		}

		final Set<String> extensions = Sets.newTreeSet();
		final FluentIterable<File> files = FluentIterable
				.from(Files.fileTraverser().depthFirstPreOrder(new File(".")))
				.filter(new Predicate<File>()
				{
					@Override
					public boolean apply(final File p_File)
					{
						return p_File.isFile();
					}
				});
		for (final File file : files)
		{
			final String name = file.getName();
			if (name.contains(".") && name.charAt(0) != '.')
			{
				extensions.add(Files.getFileExtension(name));
			}
		}

		for (final String extension : extensions)
		{
			System.out.println(extension);
		}
	}

	/**
	 * Print out the option and description to the log info stream.
	 * 
	 * @param p_Opt
	 *            The option (e.g. -h)
	 * @param p_OptDescription
	 *            The option description
	 */
	private static void printOpt(final String p_Opt,
			final String p_OptDescription)
	{
		log.info(String.format("\t%s%n\t\t%s%n", p_Opt, p_OptDescription));
	}

	/**
	 * Print the usage for the commandline options
	 */
	public static void printUsage()
	{
		log.info("Lists the extensions found recursively from the directory root.");
		log.info("Usage: ");
		printOpt("", "No options");
		// printOpt("-s", "Convert spaces to underscores");
	}
}
